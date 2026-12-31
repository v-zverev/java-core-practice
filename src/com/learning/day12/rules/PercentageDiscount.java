package com.learning.day12.rules;

import com.learning.day12.discount.OrderDiscount;
import com.learning.day12.service.Utilities;

public class PercentageDiscount extends OrderDiscount {
    private final int percentage;

    public PercentageDiscount(int minimumAmount, int percentage) {
        super(minimumAmount);
        Utilities.rangeCheck(1, 100, percentage);
        this.percentage = percentage;
    }

    @Override
    protected int calculateDiscount(int orderAmount) {
        return orderAmount * percentage / 100;
    }
}
