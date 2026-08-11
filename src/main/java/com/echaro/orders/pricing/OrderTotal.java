package com.echaro.orders.pricing;

import java.math.BigDecimal;

/**
 * The result of pricing an order. The legacy code only returned the final
 * total as a double and printed everything else as a side effect, which
 * made it impossible to use the calculation without also triggering a
 * println. This gives callers (tests, UIs, receipts, invoices) a plain
 * data object instead.
 */
public record OrderTotal(BigDecimal subtotal, BigDecimal discount, BigDecimal tax,
                          BigDecimal shipping, BigDecimal total) {
}
