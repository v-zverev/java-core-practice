package com.learning.day11.delivery;

import com.learning.day11.model.Parcel;

public class DeliveryCalculator {
    private final int basePrice;
    private static final int PACKAGING_PRICE = 50;

    public DeliveryCalculator(int basePrice) {
        if (basePrice < 0 || basePrice > 10_000) {
            throw new IllegalArgumentException("Base price must be in range 0 - 10.000!");
        }
        this.basePrice = basePrice;
    }

    public int calculate(Parcel parcel) {
        if (parcel == null) {
            throw new IllegalArgumentException("Parcel can't be NULL!");
        }
        return basePrice + TariffRules.weightFee(parcel.weightGrams());
    }

    public int calculate(Parcel parcel, boolean withPackaging) {
        int priceWithoutPackaging = calculate(parcel);
        return withPackaging ? priceWithoutPackaging + PACKAGING_PRICE : priceWithoutPackaging;
    }

    protected int basePrice() {
        return basePrice;
    }
}
