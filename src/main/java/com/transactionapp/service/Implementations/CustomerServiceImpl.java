package com.transactionapp.service.Implementations;

import com.transactionapp.model.Customer;
import com.transactionapp.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final Map<String, Customer> customerDb = new ConcurrentHashMap<>();



    private void loadSampleRequests() {
        customerDb.put("CUST001", new Customer("CUST001", "ABC Enterprises", "BUSINESS", 5, List.of("10001", "10002")));
        customerDb.put("CUST002", new Customer("CUST002", "John Doe", "RETAIL", 3, List.of("20001")));
        customerDb.put("CUST003", new Customer("CUST003", "Jane Smith", "RETAIL", 6, List.of("30001", "30002")));
    }

    public CustomerServiceImpl() {
        loadSampleRequests();
    }


    @Override
    public Customer getCustomerByAccount(String accountNumber) {
        return customerDb.values().stream()
                .filter(customer -> customer.getAccounts().contains(accountNumber))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No customer found for account: " + accountNumber));
    }

    public Collection<Customer> getAllCustomers() {
        return customerDb.values();
    }
}

