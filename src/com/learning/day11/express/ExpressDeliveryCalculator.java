package com.learning.day11.express;

import com.learning.day11.delivery.DeliveryCalculator;
import com.learning.day11.model.Parcel;

public class ExpressDeliveryCalculator extends DeliveryCalculator {
    public ExpressDeliveryCalculator(int basePrice) {
        super(basePrice);
    }

    @Override
    public int calculate(Parcel parcel) {
        return super.calculate(parcel) + super.basePrice();
    }
}
