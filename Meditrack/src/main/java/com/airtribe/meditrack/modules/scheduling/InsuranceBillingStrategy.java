package com.airtribe.meditrack.modules.scheduling;

/**
 * Insurance billing strategy - covers 50% of the fee.
 */
public class InsuranceBillingStrategy implements BillingStrategy {
    @Override
    public double calculateBill(double consultationFee) {
        return consultationFee * 0.5;
    }

    @Override
    public String getStrategyName() {
        return "Insurance (50% Cover)";
    }
}
