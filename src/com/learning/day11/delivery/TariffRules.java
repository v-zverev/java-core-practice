package com.learning.day11.delivery;

class TariffRules {
    private TariffRules() {

    }

    static int weightFee(int weightGrams) {
        if (weightGrams < 1 || weightGrams > 30_000) {
            throw new IllegalArgumentException("Mass of parcel must be in range 1 - 30.000 grams!");
        }
        return Math.ceilDiv(weightGrams, 1000) * 40;
    }
}
