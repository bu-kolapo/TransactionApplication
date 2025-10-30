package com.transactionapp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Airtime {
    private String sourceAccount;
    private String networkProvider;
    private double amount;
    private String phoneNumber;
}
