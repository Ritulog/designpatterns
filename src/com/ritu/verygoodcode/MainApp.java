package com.ritu.verygoodcode;

public class MainApp {

    public static void main(String[] args) {

        DiscountCalculator regularCalc =
                new DiscountCalculator(new RegularDiscount());

        DiscountCalculator premiumCalc =
                new DiscountCalculator(new PremiumDiscount());

        DiscountCalculator vipCalc =
                new DiscountCalculator(new VipDiscount());

        System.out.println("REGULAR discount: " +
                regularCalc.calculateDiscount(1000));

        System.out.println("PREMIUM discount: " +
                premiumCalc.calculateDiscount(2000));

        System.out.println("VIP discount: " +
                vipCalc.calculateDiscount(3000));
    }
}
