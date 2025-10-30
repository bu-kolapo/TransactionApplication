package com.transactionapp.service;

import com.transactionapp.model.Customer;

import java.util.Collection;

public interface CustomerService {

    Customer getCustomerByAccount(String accountNumber);

    Collection<Customer> getAllCustomers();
}
