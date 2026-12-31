package com.learning.day12.discount;

import com.learning.day12.api.PriceRule;
import com.learning.day12.service.Utilities;

public abstract class OrderDiscount implements PriceRule {
    private final int minimumAmount;

    protected OrderDiscount(int minimumAmount) {
        Utilities.rangeCheck(minimumAmount);
        this.minimumAmount = minimumAmount;
    }

    @Override
    public final int apply(int orderAmount) {
        Utilities.rangeCheck(orderAmount);
        return orderAmount >= minimumAmount ? Math.max(orderAmount - calculateDiscount(orderAmount), 0) : orderAmount;
    }

    protected abstract int calculateDiscount(int orderAmount);
}
