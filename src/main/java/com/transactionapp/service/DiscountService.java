package com.transactionapp.service;

import com.transactionapp.TransactionType;
import com.transactionapp.dto.CustomerRequest;
import com.transactionapp.model.Customer;

public interface DiscountService {

    Double calculateDiscount(Customer customer, TransactionType type, double amount, int monthlyTxnCount);
}
