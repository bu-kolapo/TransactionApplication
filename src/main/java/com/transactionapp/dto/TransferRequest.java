package com.transactionapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {

    private String sourceAccount;
    private String destinationAccount;
    private double amount;
    private  String idempotencyKey = UUID.randomUUID().toString();
}
