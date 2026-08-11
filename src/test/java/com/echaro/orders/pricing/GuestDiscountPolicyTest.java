package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;
import com.echaro.orders.LineItem;
import com.echaro.orders.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;

class GuestDiscountPolicyTest {

    @Test
    void guestsNeverGetADiscount() {
        Order order = new Order(CustomerType.GUEST,
                List.of(new LineItem("item", new BigDecimal("500"), 1)), false, "CA");
        assertMoneyEquals("0", new GuestDiscountPolicy().computeDiscount(order, order.subtotal()));
    }
}
