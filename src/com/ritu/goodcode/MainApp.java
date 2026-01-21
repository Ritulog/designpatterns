package com.ritu.goodcode;

public class MainApp {

    public static void main(String[] args) {

        DiscountCalculator calculator = new DiscountCalculator();

        double discount1 = calculator.calculateDiscount(UserType.REGULAR, 1000);
        double discount2 = calculator.calculateDiscount(UserType.PREMIUM, 2000);
        double discount3 = calculator.calculateDiscount(UserType.VIP, 3000);

        System.out.println("REGULAR discount: " + discount1);
        System.out.println("PREMIUM discount: " + discount2);
        System.out.println("VIP discount: " + discount3);
    }
}
