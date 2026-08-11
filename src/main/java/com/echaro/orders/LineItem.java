package com.echaro.orders;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * A single line on an order. Uses BigDecimal for unitPrice, not double --
 * the legacy version priced everything in double and accumulated visible
 * rounding error (e.g. "$84.97999999999999" instead of "$84.98").
 */
public record LineItem(String name, BigDecimal unitPrice, int quantity) {

    public LineItem {
        Objects.requireNonNull(name, "name must not be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        Objects.requireNonNull(unitPrice, "unitPrice must not be null");
        if (unitPrice.signum() < 0) {
            throw new IllegalArgumentException("unitPrice must not be negative: " + unitPrice);
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + quantity);
        }
    }

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
