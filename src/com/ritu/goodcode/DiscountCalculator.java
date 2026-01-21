package com.ritu.goodcode;

public class DiscountCalculator {

    public double calculateDiscount(UserType userType, double amount) {

        if (userType == UserType.REGULAR) {
            return amount * 0.05;
        } else if (userType == UserType.PREMIUM) {
            return amount * 0.10;
        } else if (userType == UserType.VIP) {
            return amount * 0.20;
        } else {
            return 0;
        }
    }
}
