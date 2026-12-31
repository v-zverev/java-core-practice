package com.learning.day12.service;

import com.learning.day12.api.PriceRule;

public class BestPrice {
    private BestPrice() {}

    public static int find(int orderAmount, PriceRule[] rules) {
        Utilities.rangeCheck(orderAmount);
        Utilities.nullCheck(rules);
        int bestPrice = orderAmount;
        for (PriceRule rule : rules) {
            Utilities.nullCheck(rule);
            int currentRuleAmount = rule.apply(orderAmount);
            if (currentRuleAmount < bestPrice) {
                bestPrice = currentRuleAmount;
            }
        }
        return bestPrice;
    }
}
