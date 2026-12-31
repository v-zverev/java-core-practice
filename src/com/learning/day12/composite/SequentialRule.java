package com.learning.day12.composite;

import com.learning.day12.api.PriceRule;
import com.learning.day12.service.Utilities;

public class SequentialRule implements PriceRule {
    private final PriceRule first;
    private final PriceRule second;

    public SequentialRule(PriceRule first, PriceRule second) {
        Utilities.nullCheck(first);
        Utilities.nullCheck(second);
        this.first = first;
        this.second = second;
    }

    @Override
    public int apply(int orderAmount) {
        Utilities.rangeCheck(orderAmount);
        return second.apply(first.apply(orderAmount));
    }
}
