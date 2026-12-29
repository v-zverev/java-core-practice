package com.learning.day11.app;

import com.learning.day11.delivery.*;
import com.learning.day11.express.ExpressDeliveryCalculator;
import com.learning.day11.model.Parcel;

public class Day11Test {
    public static void main(String[] args) {
        Parcel parcel1 = new Parcel("TRACK12345", 1);
        Parcel parcel2 = new Parcel("   5469erFTF", 1000);
        Parcel parcel3 = new Parcel("track1234", 1001);
        Parcel parcel4 = new Parcel("  ABF12wewWWW3  ", 1500);
        Parcel parcel5 = new Parcel("grtR4FR", 2000);
        Parcel parcel6 = new Parcel("dlFE4e", 30_000);
        Parcel[] arrayOfParcels = {parcel1, parcel2, parcel3, parcel4, parcel5, parcel6};
        DeliveryCalculator baseCalculator1 = new DeliveryCalculator(100);
        DeliveryCalculator baseCalculator2 = new DeliveryCalculator(500);
        DeliveryCalculator baseCalculator3 = new DeliveryCalculator(0);
        DeliveryCalculator baseCalculator4 = new DeliveryCalculator(10_000);
        DeliveryCalculator expressCalculator1 = new ExpressDeliveryCalculator(100);
        DeliveryCalculator expressCalculator2 = new ExpressDeliveryCalculator(500);
        DeliveryCalculator expressCalculator3 = new ExpressDeliveryCalculator(0);
        DeliveryCalculator expressCalculator4 = new ExpressDeliveryCalculator(10_000);
        DeliveryCalculator[] arrayOfCalculators = {baseCalculator1, baseCalculator2,
                baseCalculator3, baseCalculator4,
                expressCalculator1, expressCalculator2,
                expressCalculator3, expressCalculator4};
        for (Parcel parcel : arrayOfParcels) {
            for (DeliveryCalculator calculator : arrayOfCalculators) {
                printDeliveryInfo(calculator, parcel);
            }
        }
    }

    public static void printDeliveryInfo(DeliveryCalculator calculator, Parcel parcel) {
        String firstOutString = "Трек-номер посылки: " + parcel.trackingNumber(),
                secondOutString = "Вес посылки (г): " + parcel.weightGrams(),
                thirdOutString = "Стоимость доставки без упаковки: " + calculator.calculate(parcel, false),
                fourthOutString = "Стоимость доставки с упаковкой: " + calculator.calculate(parcel, true);
        int maxLengthOfString = Math.max(Math.max(firstOutString.length(), secondOutString.length()),Math.max(thirdOutString.length(), fourthOutString.length()));
        String separatorString = "=".repeat(maxLengthOfString);
        System.out.println(separatorString);
        System.out.println(firstOutString);
        System.out.println(secondOutString);
        System.out.println(thirdOutString);
        System.out.println(fourthOutString);
        System.out.println(separatorString);
    }
}
