package com.transactionapp.service;

import com.transactionapp.model.Transaction;

public interface IdempotencyService {

    /**
     * Checks whether a request with the given key has already been processed.
     *
     * @param key unique idempotency key from client or generated internally
     * @return true if the key has already been processed
     */
    boolean isProcessed(String key);

    /**
     * Stores the processed transaction under the given idempotency key.
     * If the key already exists, returns the previously stored transaction.
     *
     * @param key unique idempotency key
     * @param newTransaction transaction to register
     * @return the stored (or existing) transaction
     */
    Transaction process(String key, Transaction newTransaction);
}
