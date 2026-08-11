package com.echaro.orders;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {

    @Test
    void subtotalSumsAllLineItems() {
        Order order = new Order(
                CustomerType.REGULAR,
                List.of(
                        new LineItem("A", new BigDecimal("10.00"), 2),
                        new LineItem("B", new BigDecimal("5.50"), 3)
                ),
                false,
                "CA"
        );

        assertEquals(new BigDecimal("36.50"), order.subtotal());
    }

    @Test
    void rejectsEmptyItemList() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order(CustomerType.GUEST, List.of(), false, "CA"));
    }

    @Test
    void rejectsNullCustomerType() {
        List<LineItem> items = List.of(new LineItem("A", BigDecimal.ONE, 1));
        assertThrows(NullPointerException.class,
                () -> new Order(null, items, false, "CA"));
    }
}
