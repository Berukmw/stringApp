package com.pluralsight;

public class Main {

    public static void main(String[] args) {
        step1();
        step2();
        step3();
    }

    // answers for step 1

    public static void step1() {
        String favColor = "blue";
        int startYearForClass = 2016;
        char middleInitial = 'M';
        boolean havePets = true;
        String niceMessage = "Have a great day!";

        System.out.println(favColor);
        System.out.println(startYearForClass);
        System.out.println(middleInitial);
        System.out.println(havePets);
        System.out.println(niceMessage);

    }

    //  answers for step 2

    public static void step2() {
        byte numberOfDaysInWeek = 7;
        double priceOfCoffee = 4.99;
        char favLetter = 'B';
        boolean isRaining = false;

        System.out.println(numberOfDaysInWeek + " " + "$" + priceOfCoffee + " " + favLetter + " "+ isRaining);
    }

    //    answers for step 3

    public static void step3() {
        String itemName = "apples";
        double itemPrice = 2.37;
        int quantity = 3;

        double total = itemPrice * quantity;

        System.out.println("You bought " + quantity + " " + itemName + " for $" + total);
    }

}

