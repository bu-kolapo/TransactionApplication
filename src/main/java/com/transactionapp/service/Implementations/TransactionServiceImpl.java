package com.transactionapp.service.Implementations;


import com.transactionapp.TransactionType;
import com.transactionapp.dto.AirtimeRequest;
import com.transactionapp.dto.CustomerRequest;
import com.transactionapp.dto.TransferRequest;
import com.transactionapp.model.Customer;
import com.transactionapp.model.Transaction;
import com.transactionapp.service.CustomerService;
import com.transactionapp.service.DiscountService;
import com.transactionapp.service.IdempotencyService;
import com.transactionapp.service.TransactionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final DiscountService discountService;
    private final CustomerService customerService;
    private final IdempotencyService idempotencyService;

    private final Map<String, List<Transaction>> transactionDb = new ConcurrentHashMap<>();

    public TransactionServiceImpl(DiscountService discountService, CustomerService customerService, IdempotencyService idempotencyService) {
        this.discountService = discountService;
        this.customerService = customerService;
        this.idempotencyService = idempotencyService;
    }



    public Transaction doTransfer(TransferRequest transferRequest) {

        String idempotencyKey = transferRequest.getIdempotencyKey();
        if (idempotencyKey == null || idempotencyKey.isEmpty()) {
            idempotencyKey = UUID.randomUUID().toString();
            transferRequest.setIdempotencyKey(idempotencyKey);
        }

        if (idempotencyService.isProcessed(idempotencyKey)) {
            return idempotencyService.process(idempotencyKey, null);
        }

        // 1️⃣  Get customer who owns the source account
        Customer customer = customerService.getCustomerByAccount(transferRequest.getSourceAccount());
        // 2️⃣  Get how many transactions they’ve done this month
        int monthlyTxnCount = getMonthlyAccountNumberTransfer(transferRequest.getSourceAccount());
        // 3️⃣  Apply discount rules
        double discountRate = discountService.calculateDiscount(customer, TransactionType.TRANSFER, transferRequest.getAmount(), monthlyTxnCount);

        // 4️⃣  Compute discounted amount
        double discountedAmount = transferRequest.getAmount() - (transferRequest.getAmount() * discountRate);
        // 5️⃣  Create a Transaction record
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                transferRequest.getSourceAccount(),
                TransactionType.TRANSFER,
                discountedAmount,
                discountRate,
                LocalDateTime.now(),
                "Transfer to " + transferRequest.getDestinationAccount()
        );
        // 6️⃣  Save transaction in in-memory "DB"
        transactionDb.computeIfAbsent(transferRequest.getSourceAccount(), k -> new ArrayList<>()).add(txn);
        idempotencyService.process(idempotencyKey, txn);
        // 7️⃣  Return transaction object
        return txn;
    }

    public Transaction buyAirtime(AirtimeRequest airtimeRequest) {
        Customer customer = customerService.getCustomerByAccount(airtimeRequest.getSourceAccount());

        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                airtimeRequest.getSourceAccount(),
                TransactionType.AIRTIME,
                airtimeRequest.getAmount(),
                0.0,
                LocalDateTime.now(),
                "Airtime purchase for " + airtimeRequest.getPhoneNumber()
        );

        transactionDb.computeIfAbsent(airtimeRequest.getSourceAccount(), k -> new ArrayList<>()).add(txn);
        return txn;
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return transactionDb.getOrDefault(accountNumber, Collections.emptyList());
    }

    private int getMonthlyAccountNumberTransfer(String accountNumber) {
        return (int) transactionDb.getOrDefault(accountNumber, Collections.emptyList())
                .stream()
                .filter(transfer -> transfer.getTimestamp().getMonth() == LocalDateTime.now().getMonth() &&
                transfer.getTimestamp().getYear() == LocalDateTime.now().getYear())
                .count();
    }

}