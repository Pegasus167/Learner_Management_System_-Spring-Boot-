package com.airtribe.meditrack.modules.scheduling;

/**
 * Billing strategy interface.
 */
public interface BillingStrategy {
    /**
     * Calculates the final bill amount.
     *
     * @param consultationFee doctor's consultation fee
     * @return final bill amount
     */
    double calculateBill(double consultationFee);

    /**
     * Gets the strategy name.
     *
     * @return strategy name
     */
    String getStrategyName();
}
