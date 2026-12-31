package com.learning.day12.rules;

import com.learning.day12.discount.OrderDiscount;
import com.learning.day12.service.Utilities;

public class FixedDiscount extends OrderDiscount {
    private final int discountAmount;

    public FixedDiscount(int minimumAmount, int discountAmount) {
        super(minimumAmount);
        Utilities.rangeCheck(1, Utilities.MAXIMUM_AMOUNT, discountAmount);
        this.discountAmount = discountAmount;
    }

    @Override
    protected int calculateDiscount(int orderAmount) {
        return discountAmount;
    }
}
