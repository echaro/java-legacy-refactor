package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;
import com.echaro.orders.LineItem;
import com.echaro.orders.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;

class RegularDiscountPolicyTest {

    private final RegularDiscountPolicy policy = new RegularDiscountPolicy();

    private Order regularOrder(boolean isMember, BigDecimal itemPrice) {
        return new Order(CustomerType.REGULAR,
                List.of(new LineItem("item", itemPrice, 1)), isMember, "CA");
    }

    @Test
    void memberAlwaysGetsEightPercentRegardlessOfSpend() {
        Order order = regularOrder(true, new BigDecimal("10"));
        assertMoneyEquals("0.80", policy.computeDiscount(order, order.subtotal()));
    }

    @Test
    void nonMemberOverTwoHundredGetsThreePercent() {
        Order order = regularOrder(false, new BigDecimal("250"));
        assertMoneyEquals("7.50", policy.computeDiscount(order, order.subtotal()));
    }

    @Test
    void nonMemberAtOrUnderTwoHundredGetsNoDiscount() {
        Order order = regularOrder(false, new BigDecimal("200"));
        assertMoneyEquals("0.00", policy.computeDiscount(order, order.subtotal()));
    }
}
