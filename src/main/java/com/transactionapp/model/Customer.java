package com.transactionapp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Customer {



    private String customerId;
    private String name;
    private String customerType; // BUSINESS or RETAIL
    private int yearsAsCustomer;
    private List<String> accounts; // multiple accounts per customer

}
