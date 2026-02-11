package com.airtribe.meditrack.modules.scheduling;

/**
 * Cash billing strategy - applies a 10% discount.
 */
public class CashBillingStrategy implements BillingStrategy {
    @Override
    public double calculateBill(double consultationFee) {
        return consultationFee * 0.9;
    }

    @Override
    public String getStrategyName() {
        return "Cash (10% Discount)";
    }
}
