package com.echaro.orders;

import com.echaro.orders.pricing.OrderTotal;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(
                CustomerType.VIP,
                List.of(
                        new LineItem("Widget", new BigDecimal("19.99"), 2),
                        new LineItem("Gadget", new BigDecimal("45.00"), 1)
                ),
                true,
                "CA"
        );

        OrderProcessor processor = new OrderProcessor();
        OrderTotal total = processor.price(order);

        System.out.print(new ReceiptFormatter().format(order, total));
        System.out.println("Returned total: " + total.total());
    }
}
