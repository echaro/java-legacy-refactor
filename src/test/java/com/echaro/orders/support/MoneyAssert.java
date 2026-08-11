package com.echaro.orders.support;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * BigDecimal.equals() considers scale significant (150.00 != 150.0), which
 * makes it the wrong tool for asserting monetary values are "the same
 * amount." compareTo() ignores scale and compares actual numeric value,
 * which is almost always what a test actually wants to assert.
 */
public final class MoneyAssert {

    private MoneyAssert() {
    }

    public static void assertMoneyEquals(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual),
                () -> "expected " + expected + " but was " + actual);
    }

    public static void assertMoneyEquals(String expected, BigDecimal actual) {
        assertMoneyEquals(new BigDecimal(expected), actual);
    }
}
