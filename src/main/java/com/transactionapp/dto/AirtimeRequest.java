package com.transactionapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AirtimeRequest {

    private String sourceAccount;
    private String networkProvider;
    private double amount;
    private String phoneNumber;
}
