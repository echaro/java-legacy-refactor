package com.echaro.orders.pricing;

import com.echaro.orders.Order;

import java.math.BigDecimal;

/**
 * VIP customers get a bigger discount, and members get more than
 * non-members. Same thresholds as the legacy implementation:
 * member + subtotal &gt; $100 -&gt; 20%, member otherwise -&gt; 15%,
 * non-member + subtotal &gt; $100 -&gt; 10%, non-member otherwise -&gt; 5%.
 */
public class VipDiscountPolicy implements DiscountPolicy {

    private static final BigDecimal HIGH_SPEND_THRESHOLD = new BigDecimal("100");
    private static final BigDecimal MEMBER_HIGH_SPEND_RATE = new BigDecimal("0.20");
    private static final BigDecimal MEMBER_LOW_SPEND_RATE = new BigDecimal("0.15");
    private static final BigDecimal NON_MEMBER_HIGH_SPEND_RATE = new BigDecimal("0.10");
    private static final BigDecimal NON_MEMBER_LOW_SPEND_RATE = new BigDecimal("0.05");

    @Override
    public BigDecimal computeDiscount(Order order, BigDecimal subtotal) {
        boolean highSpend = subtotal.compareTo(HIGH_SPEND_THRESHOLD) > 0;
        BigDecimal rate;
        if (order.isMember()) {
            rate = highSpend ? MEMBER_HIGH_SPEND_RATE : MEMBER_LOW_SPEND_RATE;
        } else {
            rate = highSpend ? NON_MEMBER_HIGH_SPEND_RATE : NON_MEMBER_LOW_SPEND_RATE;
        }
        return subtotal.multiply(rate);
    }
}
