package com.echaro.orders;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        List<String> items = Arrays.asList("Widget", "Gadget");
        List<Double> prices = Arrays.asList(19.99, 45.00);
        List<Integer> quantities = Arrays.asList(2, 1);

        double total = processor.processOrder("VIP", items, prices, quantities, true, "CA");
        System.out.println("Returned total: " + total);
    }
}
