package com.echaro.orders.pricing;

import com.echaro.orders.CustomerType;

import java.util.Map;

/**
 * Replaces the legacy if/else-if chain on customerType strings with a
 * lookup keyed by the CustomerType enum, so an unhandled type is a
 * compile-time-checked map key rather than a silently-falls-through branch.
 */
public final class DiscountPolicyFactory {

    private static final Map<CustomerType, DiscountPolicy> POLICIES = Map.of(
            CustomerType.VIP, new VipDiscountPolicy(),
            CustomerType.REGULAR, new RegularDiscountPolicy(),
            CustomerType.GUEST, new GuestDiscountPolicy()
    );

    private DiscountPolicyFactory() {
    }

    public static DiscountPolicy forCustomerType(CustomerType customerType) {
        DiscountPolicy policy = POLICIES.get(customerType);
        if (policy == null) {
            throw new IllegalArgumentException("No discount policy configured for " + customerType);
        }
        return policy;
    }
}
