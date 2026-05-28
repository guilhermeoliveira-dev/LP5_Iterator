package org.example.ledger;

import java.util.List;
import java.util.NoSuchElementException;

public class CompletedTransactionIterator implements TransactionIterator {

    private final List<Transaction> transactions;
    private int position = 0;

    public CompletedTransactionIterator(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public boolean hasNext() {
        while (position < transactions.size()) {
            if ("COMPLETED".equals(transactions.get(position).getStatus())) {
                return true;
            }
            position++;
        }
        return false;
    }

    @Override
    public Transaction next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Transaction t = transactions.get(position);
        position++;
        return t;
    }
}