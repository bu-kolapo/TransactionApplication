package com.transactionapp.service.Implementations;

import com.transactionapp.model.Transaction;
import com.transactionapp.service.IdempotencyService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class IdempotencyServiceImpl implements IdempotencyService {

    // In-memory store: key -> transaction
    private final Map<String, Transaction> idempotentRequests = new ConcurrentHashMap<>();

    @Override
    public synchronized Transaction process(String key, Transaction newTransaction) {
        // If already processed, return existing transaction
        if (idempotentRequests.containsKey(key)) {
            return idempotentRequests.get(key);
        }

        // If newTransaction is null and not yet processed, return null
        if (newTransaction == null) {
            return null;
        }

        // Store and return
        idempotentRequests.put(key, newTransaction);
        return newTransaction;
    }

    @Override
    public boolean isProcessed(String key) {
        return idempotentRequests.containsKey(key);
    }
}
