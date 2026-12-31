package com.learning.day12.bonus;

import com.learning.day12.api.*;
import com.learning.day12.service.Utilities;

public class BonusWallet implements BalanceView, PriceRule{
    private final int balance;

    public BonusWallet(int balance){
        Utilities.rangeCheck(balance);
        this.balance = balance;
    }

    @Override
    public int apply(int orderAmount) {
        Utilities.rangeCheck(orderAmount);
        int maxDiscountByBonus = orderAmount * 20 / 100;
        return orderAmount - Math.min(maxDiscountByBonus, balance);
    }

    @Override
    public int balance() {
        return balance;
    }
}
