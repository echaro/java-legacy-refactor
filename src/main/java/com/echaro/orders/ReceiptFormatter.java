package com.echaro.orders;

import com.echaro.orders.pricing.OrderTotal;

/** Formats an order and its pricing result as a printable receipt string. */
public class ReceiptFormatter {

    public String format(Order order, OrderTotal total) {
        StringBuilder sb = new StringBuilder();
        sb.append("---- RECEIPT ----\n");
        for (LineItem item : order.items()) {
            sb.append(item.name())
                    .append(" x").append(item.quantity())
                    .append(" @ $").append(item.unitPrice())
                    .append('\n');
        }
        sb.append("Subtotal: $").append(total.subtotal()).append('\n');
        sb.append("Discount: -$").append(total.discount()).append('\n');
        sb.append("Tax: $").append(total.tax()).append('\n');
        sb.append("Shipping: $").append(total.shipping()).append('\n');
        sb.append("TOTAL: $").append(total.total()).append('\n');
        return sb.toString();
    }
}
