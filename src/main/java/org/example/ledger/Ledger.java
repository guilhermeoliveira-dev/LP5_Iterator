package org.example.ledger;

import java.util.ArrayList;
import java.util.List;

public class Ledger implements TransactionCollection {

    private final List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    @Override
    public TransactionIterator createAllIterator() {
        return new DefaultTransactionIterator(transactions);
    }

    @Override
    public TransactionIterator createCompletedIterator() {
        return new CompletedTransactionIterator(transactions);
    }
}