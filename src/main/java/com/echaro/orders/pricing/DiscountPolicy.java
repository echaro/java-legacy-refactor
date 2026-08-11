package com.echaro.orders.pricing;

import com.echaro.orders.Order;

import java.math.BigDecimal;

/** Computes the discount for an order's subtotal. One implementation per customer type. */
public interface DiscountPolicy {
    BigDecimal computeDiscount(Order order, BigDecimal subtotal);
}
