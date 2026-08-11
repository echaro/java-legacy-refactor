package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;

class ShippingCalculatorTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    @Test
    void freeOverSeventyFiveDollars() {
        assertMoneyEquals("0", calculator.computeShipping(CustomerType.REGULAR, new BigDecimal("75.01")));
    }

    @Test
    void vipPaysReducedRateUnderThreshold() {
        assertMoneyEquals("2.99", calculator.computeShipping(CustomerType.VIP, new BigDecimal("50")));
    }

    @Test
    void nonVipPaysStandardRateUnderThreshold() {
        assertMoneyEquals("6.99", calculator.computeShipping(CustomerType.REGULAR, new BigDecimal("50")));
    }
}
