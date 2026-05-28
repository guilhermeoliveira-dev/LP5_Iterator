package org.example.ledger;

public interface TransactionIterator {

    boolean hasNext();
    Transaction next();

}
