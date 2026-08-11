package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;

import java.math.BigDecimal;

/** Free shipping over $75; otherwise VIPs pay a reduced flat rate. */
public class ShippingCalculator {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("75");
    private static final BigDecimal VIP_SHIPPING_COST = new BigDecimal("2.99");
    private static final BigDecimal STANDARD_SHIPPING_COST = new BigDecimal("6.99");

    public BigDecimal computeShipping(CustomerType customerType, BigDecimal subtotal) {
        if (subtotal.compareTo(FREE_SHIPPING_THRESHOLD) > 0) {
            return BigDecimal.ZERO;
        }
        return customerType == CustomerType.VIP ? VIP_SHIPPING_COST : STANDARD_SHIPPING_COST;
    }
}
