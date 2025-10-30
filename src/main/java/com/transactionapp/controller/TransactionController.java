package com.transactionapp.controller;

import com.transactionapp.dto.AirtimeRequest;
import com.transactionapp.dto.TransferRequest;
import com.transactionapp.model.Transaction;
import com.transactionapp.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/v1")
public class TransactionController {


    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/transfer")
    public Transaction doTransfer(@RequestBody TransferRequest request) {
        return service.doTransfer(request);
    }

    @PostMapping("/airtime")
    public Transaction buyAirtime(@RequestBody AirtimeRequest request) {
        return service.buyAirtime(request);
    }

    @GetMapping("/transactions/{accountNumber}")
    public List<Transaction> getTransactions(@PathVariable String accountNumber) {
        return service.getTransactions(accountNumber);
    }
}
