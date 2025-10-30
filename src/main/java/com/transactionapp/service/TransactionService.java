package com.transactionapp.service;


import com.transactionapp.dto.AirtimeRequest;
import com.transactionapp.dto.TransferRequest;
import com.transactionapp.model.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction doTransfer(TransferRequest transferRequest);
    Transaction buyAirtime(AirtimeRequest airtimeRequest);
    List<Transaction> getTransactions(String accountNumber);
}
