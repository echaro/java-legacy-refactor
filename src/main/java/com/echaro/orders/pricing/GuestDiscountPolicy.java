package com.echaro.orders.pricing;

import com.echaro.orders.Order;

import java.math.BigDecimal;

/** Guests get no discount, ever. */
public class GuestDiscountPolicy implements DiscountPolicy {
    @Override
    public BigDecimal computeDiscount(Order order, BigDecimal subtotal) {
        return BigDecimal.ZERO;
    }
}
