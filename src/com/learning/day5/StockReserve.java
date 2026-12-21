package com.learning.day5;

public class StockReserve {
    public static long minimumStart(int[] changes) {
        if (changes == null) {
            throw new IllegalArgumentException("Changes can't be NULL");
        }
        long lackOfGoods = 0L;
        long bufferOfIncome = 0L;
        long maxLackOfGoods = 0L;
        for (int currentChangeOfGoods : changes) {
            if (currentChangeOfGoods >= 0) {
                bufferOfIncome += currentChangeOfGoods;
            } else {
                lackOfGoods += currentChangeOfGoods + bufferOfIncome;
                maxLackOfGoods = maxLackOfGoods > lackOfGoods ? lackOfGoods : maxLackOfGoods;
                bufferOfIncome = 0L;
            }
        }
        return maxLackOfGoods < 0 ? ~maxLackOfGoods + 1 : 0;
    }
}
