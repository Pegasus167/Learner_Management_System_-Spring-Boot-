package com.airtribe.meditrack.modules.scheduling;

/**
 * Factory for creating billing strategies.
 */
public class BillFactory {
    public enum BillingType {
        CASH,
        INSURANCE
    }

    public static BillingStrategy createBillingStrategy(BillingType type) {
        return switch (type) {
            case CASH -> new CashBillingStrategy();
            case INSURANCE -> new InsuranceBillingStrategy();
        };
    }
}
