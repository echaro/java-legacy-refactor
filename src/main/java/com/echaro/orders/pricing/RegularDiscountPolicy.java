package com.echaro.orders.pricing;

import com.echaro.orders.Order;

import java.math.BigDecimal;

/**
 * Regular customers: members get a flat 8% discount; non-members get 3%
 * only once their subtotal exceeds $200. Same thresholds as legacy.
 */
public class RegularDiscountPolicy implements DiscountPolicy {

    private static final BigDecimal MEMBER_RATE = new BigDecimal("0.08");
    private static final BigDecimal NON_MEMBER_SPEND_THRESHOLD = new BigDecimal("200");
    private static final BigDecimal NON_MEMBER_RATE = new BigDecimal("0.03");

    @Override
    public BigDecimal computeDiscount(Order order, BigDecimal subtotal) {
        if (order.isMember()) {
            return subtotal.multiply(MEMBER_RATE);
        }
        if (subtotal.compareTo(NON_MEMBER_SPEND_THRESHOLD) > 0) {
            return subtotal.multiply(NON_MEMBER_RATE);
        }
        return BigDecimal.ZERO;
    }
}
