package com.echaro.orders.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaxCalculatorTest {

    private final TaxCalculator calculator = new TaxCalculator();

    @Test
    void computesCaliforniaTax() {
        assertMoneyEquals("7.25", calculator.computeTax("CA", new BigDecimal("100")));
    }

    @Test
    void oregonHasNoSalesTax() {
        assertMoneyEquals("0.00", calculator.computeTax("OR", new BigDecimal("100")));
    }

    @Test
    void unknownStateThrowsInsteadOfGuessingARate() {
        // Legacy behavior silently applied a guessed 5% for any unrecognized
        // state. That's the kind of bug that overcharges or undercharges
        // real customers without anyone noticing -- fail loudly instead.
        assertThrows(IllegalArgumentException.class,
                () -> calculator.computeTax("ZZ", new BigDecimal("100")));
    }
}
