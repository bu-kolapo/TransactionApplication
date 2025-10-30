package com.transactionapp.dto;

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
public class TransactionRequest {
    private String transactionId;
    private String accountNumber;
    private TransactionType type;
    private double amount;
    private double discountApplied;
    private LocalDateTime timestamp;
    private String description;
}
