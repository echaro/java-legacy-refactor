package com.echaro.orders;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public record Order(CustomerType customerType, List<LineItem> items, boolean isMember, String shippingState) {

    public Order {
        Objects.requireNonNull(customerType, "customerType must not be null");
        Objects.requireNonNull(items, "items must not be null");
        if (items.isEmpty()) {
            throw new IllegalArgumentException("order must contain at least one line item");
        }
        Objects.requireNonNull(shippingState, "shippingState must not be null");
        items = List.copyOf(items); // defensive copy, keeps the record immutable
    }

    public BigDecimal subtotal() {
        return items.stream()
                .map(LineItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
