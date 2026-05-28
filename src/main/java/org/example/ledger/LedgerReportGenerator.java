package org.example.ledger;

import org.example.log.ILogger;
import org.example.log.LogType;

public class LedgerReportGenerator {

    private final ILogger logger;

    public LedgerReportGenerator(ILogger logger) {
        this.logger = logger;
    }

    public void generateRevenueReport(TransactionCollection collection) {
        TransactionIterator iterator = collection.createCompletedIterator();
        double totalRevenue = 0;

        while (iterator.hasNext()) {
            Transaction t = iterator.next();
            logger.log(LogType.SYSTEM, "Valid Transaction Processed: " + t.getId() + " | $" + t.getAmount());
            totalRevenue += t.getAmount();
        }

        logger.log(LogType.SYSTEM, "Total Revenue: $" + totalRevenue);
    }
}
