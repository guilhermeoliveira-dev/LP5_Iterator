package org.example.ledger;

public interface TransactionCollection {

    TransactionIterator createAllIterator();
    TransactionIterator createCompletedIterator();

}
