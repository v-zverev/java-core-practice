package com.learning.day12.composite;

import com.learning.day12.api.PriceRule;
import com.learning.day12.service.BestPrice;
import com.learning.day12.service.Utilities;

public class BestOfRule implements PriceRule {
    private final PriceRule[] rules;

    public BestOfRule(PriceRule[] rules) {
        Utilities.nullCheck(rules);
        PriceRule[] copyOfRules = new PriceRule[rules.length];
        for (int i = 0; i < rules.length; i++) {
            PriceRule currentRule = rules[i];
            Utilities.nullCheck(currentRule);
            copyOfRules[i] = currentRule;
        }
        this.rules = copyOfRules;
    }

    @Override
    public int apply(int orderAmount) {
        return BestPrice.find(orderAmount, rules);
    }
}
