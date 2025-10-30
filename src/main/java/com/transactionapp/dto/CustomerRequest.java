package com.transactionapp.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {

    private String accountNumber;
    private String name;
    private String customerType; // BUSINESS or RETAIL
    private int yearsAsCustomer;
}
