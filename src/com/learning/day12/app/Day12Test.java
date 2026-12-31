package com.learning.day12.app;

import com.learning.day12.api.PriceRule;
import com.learning.day12.bonus.BonusWallet;
import com.learning.day12.composite.BestOfRule;
import com.learning.day12.composite.SequentialRule;
import com.learning.day12.rules.*;

public class Day12Test {
    public static void main(String[] args) {
        PriceRule fixed = new FixedDiscount(1000, 300);
        PriceRule percentage = new PercentageDiscount(1000, 15);
        BonusWallet bonus = new BonusWallet(400);
        PriceRule[] rules = new PriceRule[] {fixed, percentage};
        BestOfRule comparator = new BestOfRule(rules);
        SequentialRule maxDiscount = new SequentialRule(comparator, bonus);
        int[] orderAmounts = {0, 999, 1000, 1001, 1500, 1999, 2000, 3000, 10_000, 1_000_000};
        for (int orderAmount : orderAmounts) {
            System.out.println("\nТекущая сумма: " + orderAmount);
            printOrderDiscount(fixed, orderAmount, "Фиксированная");
            printOrderDiscount(percentage, orderAmount, "Процентная");
            System.out.println("Лучшая цена без бонусов: " + comparator.apply(orderAmount));
            System.out.println("Лучшая цена с бонусами: " + maxDiscount.apply(orderAmount));
        }
    }

    public static void printOrderDiscount(PriceRule discount, int orderAmount, String typeOfDiscount) {
        System.out.println("Сумма после применения скидки " + "(" + typeOfDiscount + ")" + ": " + discount.apply(orderAmount));
    }
}
