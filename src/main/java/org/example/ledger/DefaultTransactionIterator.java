package org.example.ledger;

import java.util.List;
import java.util.NoSuchElementException;

public class DefaultTransactionIterator implements TransactionIterator {

    private final List<Transaction> transactions;
    private int position = 0;

    public DefaultTransactionIterator(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public boolean hasNext() {
        return position < transactions.size();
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
