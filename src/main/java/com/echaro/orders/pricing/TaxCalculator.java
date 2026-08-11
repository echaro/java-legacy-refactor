package com.echaro.orders.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

/**
 * Legacy behavior: an unrecognized state silently taxed at a guessed 5%,
 * which is the kind of thing that quietly overcharges or undercharges
 * customers in states nobody tested. This version fails loudly instead --
 * callers must either add the state's real rate or explicitly decide what
 * an "unknown state" should do at the call site.
 */
public class TaxCalculator {

    private final Map<String, BigDecimal> stateTaxRates;

    public TaxCalculator() {
        this(Map.of(
                "CA", new BigDecimal("0.0725"),
                "NY", new BigDecimal("0.08875"),
                "TX", new BigDecimal("0.0625"),
                "OR", BigDecimal.ZERO
        ));
    }

    public TaxCalculator(Map<String, BigDecimal> stateTaxRates) {
        this.stateTaxRates = Map.copyOf(stateTaxRates);
    }

    public BigDecimal computeTax(String shippingState, BigDecimal taxableAmount) {
        BigDecimal rate = stateTaxRates.get(shippingState);
        if (rate == null) {
            throw new IllegalArgumentException(
                    "No tax rate configured for state '" + shippingState
                            + "'; add it explicitly instead of guessing.");
        }
        return taxableAmount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
