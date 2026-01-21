package com.ritu.badcode;

public class DiscountCalculator {

    public double calculateDiscount(String userType, double amount) {

        if(userType.equals("REGULAR")) {
            return amount * 0.05;
        } else if(userType.equals("PREMIUM")) {
            return amount * 0.10;
        } else if(userType.equals("VIP")) {
            return amount * 0.20;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

    }
}
