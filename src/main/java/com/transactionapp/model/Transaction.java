package com.transactionapp.model;

import com.transactionapp.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

    private String transactionId;
    private String accountNumber;
    private TransactionType type;
    private double amount;
    private double discountApplied;
    private LocalDateTime timestamp;
    private String description;
}
