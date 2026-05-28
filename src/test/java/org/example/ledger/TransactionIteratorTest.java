package org.example.ledger;

import org.example.log.ILogger;
import org.example.log.MockLogger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class TransactionIteratorTest {

    private Ledger ledger;
    private MockLogger spyLogger;

    @BeforeEach
    void setUp() {
        ledger = new Ledger();
        spyLogger = MockLogger.get();

        ledger.addTransaction(new Transaction("TX-001", 100.0, "COMPLETED"));
        ledger.addTransaction(new Transaction("TX-002", 50.0, "FAILED"));
        ledger.addTransaction(new Transaction("TX-003", 200.0, "COMPLETED"));
        ledger.addTransaction(new Transaction("TX-004", 500.0, "CANCELLED"));
    }

    @Test
    void givenLedger_whenUsingDefaultIterator_thenReturnsAllTransactions() {
        TransactionIterator iterator = ledger.createAllIterator();
        int count = 0;

        while (iterator.hasNext()) {
            iterator.next();
            count++;
        }

        assertEquals(4, count);
    }

    @Test
    void givenLedger_whenUsingCompletedIterator_thenSkipsFailedAndCancelledTransactions() {
        TransactionIterator iterator = ledger.createCompletedIterator();

        assertTrue(iterator.hasNext());
        assertEquals("TX-001", iterator.next().getId());

        assertTrue(iterator.hasNext());
        assertEquals("TX-003", iterator.next().getId());

        assertFalse(iterator.hasNext());
    }

    @Test
    void givenCompletedIterator_whenNextCalledBeyondEnd_thenThrowsNoSuchElementException() {
        TransactionIterator iterator = ledger.createCompletedIterator();

        iterator.next();
        iterator.next();

        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void givenLedgerWithMixedTransactions_whenGenerateRevenueReport_thenCalculatesOnlyCompletedAmount() {
        LedgerReportGenerator reportGenerator = new LedgerReportGenerator(spyLogger);

        reportGenerator.generateRevenueReport(ledger);

        assertEquals(3, spyLogger.getLogCount());
        assertTrue(spyLogger.containsLog("Valid Transaction Processed: TX-001 | $100.0"));
        assertTrue(spyLogger.containsLog("Valid Transaction Processed: TX-003 | $200.0"));
        assertTrue(spyLogger.containsLog("Total Revenue: $300.0"));
    }
}
