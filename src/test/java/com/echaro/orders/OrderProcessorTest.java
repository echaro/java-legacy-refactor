package com.echaro.orders;

import com.echaro.orders.pricing.OrderTotal;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static com.echaro.orders.support.MoneyAssert.assertMoneyEquals;

class OrderProcessorTest {

    private final OrderProcessor processor = new OrderProcessor();

    @Test
    void pricesAFullOrderEndToEnd() {
        // Same inputs as the legacy Main.java demo, which produced
        // "$77.46989249999999" due to double rounding error. BigDecimal
        // gives an exact, correctly-rounded result instead.
        Order order = new Order(
                CustomerType.VIP,
                List.of(
                        new LineItem("Widget", new BigDecimal("19.99"), 2),
                        new LineItem("Gadget", new BigDecimal("45.00"), 1)
                ),
                true,
                "CA"
        );

        OrderTotal total = processor.price(order);

        assertMoneyEquals("84.98", total.subtotal());
        assertMoneyEquals("12.747", total.discount());    // 15% member discount, subtotal <= $100
        assertMoneyEquals("5.24", total.tax());            // 7.25% CA tax on (subtotal - discount), rounded
        assertMoneyEquals("0", total.shipping());          // subtotal > $75 -> free shipping
        assertMoneyEquals("77.473", total.total());
    }

    @Test
    void guestPaysFullPriceWithStandardShippingUnderThreshold() {
        Order order = new Order(
                CustomerType.GUEST,
                List.of(new LineItem("Widget", new BigDecimal("10.00"), 1)),
                false,
                "TX"
        );

        OrderTotal total = processor.price(order);

        assertMoneyEquals("10.00", total.subtotal());
        assertMoneyEquals("0", total.discount());
        assertMoneyEquals("0.63", total.tax());  // 6.25% of 10.00, rounded
        assertMoneyEquals("6.99", total.shipping());
    }
}
