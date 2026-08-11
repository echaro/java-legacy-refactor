package com.echaro.orders;

import java.util.List;

// Handles pricing, discounts, tax, shipping and receipt printing for an
// order. Grew one "quick fix" at a time; see README.md for the refactor.
public class OrderProcessor {

    public double processOrder(String customerType, List<String> items, List<Double> prices,
                                List<Integer> quantities, boolean isMember, String shippingState) {

        double subtotal = 0;
        for (int i = 0; i < items.size(); i++) {
            subtotal = subtotal + (prices.get(i) * quantities.get(i));
        }

        double discount = 0;
        if (customerType.equals("VIP")) {
            if (isMember) {
                if (subtotal > 100) {
                    discount = subtotal * 0.20;
                } else {
                    discount = subtotal * 0.15;
                }
            } else {
                if (subtotal > 100) {
                    discount = subtotal * 0.10;
                } else {
                    discount = subtotal * 0.05;
                }
            }
        } else if (customerType.equals("REGULAR")) {
            if (isMember) {
                discount = subtotal * 0.08;
            } else {
                if (subtotal > 200) {
                    discount = subtotal * 0.03;
                }
            }
        }
        // customerType "GUEST" falls through with discount = 0

        double afterDiscount = subtotal - discount;

        double taxRate = 0;
        if (shippingState.equals("CA")) {
            taxRate = 0.0725;
        } else if (shippingState.equals("NY")) {
            taxRate = 0.08875;
        } else if (shippingState.equals("TX")) {
            taxRate = 0.0625;
        } else if (shippingState.equals("OR")) {
            taxRate = 0.0;
        } else {
            taxRate = 0.05; // default guess for anywhere else
        }
        double tax = afterDiscount * taxRate;

        double shipping;
        double recomputedSubtotalForShipping = 0;
        for (int i = 0; i < items.size(); i++) {
            recomputedSubtotalForShipping += prices.get(i) * quantities.get(i);
        }
        if (recomputedSubtotalForShipping > 75) {
            shipping = 0;
        } else if (customerType.equals("VIP")) {
            shipping = 2.99;
        } else {
            shipping = 6.99;
        }

        double total = afterDiscount + tax + shipping;

        System.out.println("---- RECEIPT ----");
        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i) + " x" + quantities.get(i) + " @ $" + prices.get(i));
        }
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Discount: -$" + discount);
        System.out.println("Tax: $" + tax);
        System.out.println("Shipping: $" + shipping);
        System.out.println("TOTAL: $" + total);

        return total;
    }
}
