package com.echaro.orders;

import com.echaro.orders.pricing.DiscountPolicy;
import com.echaro.orders.pricing.DiscountPolicyFactory;
import com.echaro.orders.pricing.OrderTotal;
import com.echaro.orders.pricing.ShippingCalculator;
import com.echaro.orders.pricing.TaxCalculator;

import java.math.BigDecimal;

/**
 * Coordinates pricing for an order: subtotal, discount, tax, and shipping.
 * Unlike the legacy version, this class does no I/O -- it just computes
 * and returns an OrderTotal. Formatting/printing is ReceiptFormatter's job.
 */
public class OrderProcessor {

    private final TaxCalculator taxCalculator;
    private final ShippingCalculator shippingCalculator;

    public OrderProcessor() {
        this(new TaxCalculator(), new ShippingCalculator());
    }

    public OrderProcessor(TaxCalculator taxCalculator, ShippingCalculator shippingCalculator) {
        this.taxCalculator = taxCalculator;
        this.shippingCalculator = shippingCalculator;
    }

    public OrderTotal price(Order order) {
        BigDecimal subtotal = order.subtotal();

        DiscountPolicy discountPolicy = DiscountPolicyFactory.forCustomerType(order.customerType());
        BigDecimal discount = discountPolicy.computeDiscount(order, subtotal);

        BigDecimal afterDiscount = subtotal.subtract(discount);
        BigDecimal tax = taxCalculator.computeTax(order.shippingState(), afterDiscount);
        BigDecimal shipping = shippingCalculator.computeShipping(order.customerType(), subtotal);

        BigDecimal total = afterDiscount.add(tax).add(shipping);

        return new OrderTotal(subtotal, discount, tax, shipping, total);
    }
}
