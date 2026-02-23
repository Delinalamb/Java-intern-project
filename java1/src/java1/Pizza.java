package java1;

import java.util.Scanner;

public class Pizza {

    protected int price;
    private boolean veg;

    protected int extraCheesePrice = 100;
    protected int extraToppingsPrice = 150;
    protected int takeAwayPrice = 20;

    protected int basePizzaPrice;

    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingsAdded = false;
    private boolean isTakeAway = false;

    Scanner sc = new Scanner(System.in);

    public Pizza(boolean veg) {
        this.veg = veg;

        if (veg) {
            basePizzaPrice = 300;
        } else {
            basePizzaPrice = 400;
        }

        this.price = basePizzaPrice;
    }

    public void addExtraCheese() {
        System.out.println("Add Extra Cheese? (yes/no)");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            isExtraCheeseAdded = true;
            price += extraCheesePrice;
        }
    }

    public void addExtraToppings() {
        System.out.println("Add Extra Toppings? (yes/no)");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            isExtraToppingsAdded = true;
            price += extraToppingsPrice;
        }
    }

    public void takeAway() {
        System.out.println("Take Away? (yes/no)");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            isTakeAway = true;
            price += takeAwayPrice;
        }
    }

    public void getBill() {
        System.out.println("------ Bill ------");
        System.out.println("Base Price: " + basePizzaPrice);

        if (isExtraCheeseAdded)
            System.out.println("Extra Cheese: " + extraCheesePrice);

        if (isExtraToppingsAdded)
            System.out.println("Extra Toppings: " + extraToppingsPrice);

        if (isTakeAway)
            System.out.println("Take Away: " + takeAwayPrice);

        System.out.println("Total Price: " + price);
    }
}