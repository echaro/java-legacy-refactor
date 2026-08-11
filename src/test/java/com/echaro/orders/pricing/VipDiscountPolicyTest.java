package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;
import com.echaro.orders.LineItem;
import com.echaro.orders.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;

class VipDiscountPolicyTest {

    private final VipDiscountPolicy policy = new VipDiscountPolicy();

    private Order vipOrder(boolean isMember, BigDecimal itemPrice) {
        return new Order(CustomerType.VIP,
                List.of(new LineItem("item", itemPrice, 1)), isMember, "CA");
    }

    @Test
    void memberOverThresholdGetsTwentyPercent() {
        Order order = vipOrder(true, new BigDecimal("150"));
        assertMoneyEquals("30.00", policy.computeDiscount(order, order.subtotal()));
    }

    @Test
    void memberAtOrUnderThresholdGetsFifteenPercent() {
        Order order = vipOrder(true, new BigDecimal("100"));
        assertMoneyEquals("15.00", policy.computeDiscount(order, order.subtotal()));
    }

    @Test
    void nonMemberOverThresholdGetsTenPercent() {
        Order order = vipOrder(false, new BigDecimal("150"));
        assertMoneyEquals("15.00", policy.computeDiscount(order, order.subtotal()));
    }

    @Test
    void nonMemberAtOrUnderThresholdGetsFivePercent() {
        Order order = vipOrder(false, new BigDecimal("100"));
        assertMoneyEquals("5.00", policy.computeDiscount(order, order.subtotal()));
    }
}
