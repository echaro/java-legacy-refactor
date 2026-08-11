package com.echaro.orders;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LineItemTest {

    @Test
    void lineTotalMultipliesPriceByQuantity() {
        LineItem item = new LineItem("Widget", new BigDecimal("19.99"), 3);
        assertEquals(new BigDecimal("59.97"), item.lineTotal());
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new LineItem("Widget", new BigDecimal("-1.00"), 1));
    }

    @Test
    void rejectsZeroOrNegativeQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new LineItem("Widget", BigDecimal.TEN, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new LineItem("Widget", BigDecimal.TEN, -5));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new LineItem("   ", BigDecimal.TEN, 1));
    }
}
