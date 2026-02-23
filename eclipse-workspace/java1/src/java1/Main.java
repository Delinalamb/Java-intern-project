package java1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Pizzamania");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Delux Veg Pizza");
        System.out.println("4. Delux Non-Veg Pizza");

        int ch = sc.nextInt();

        switch (ch) {

            case 1:
                Pizza vegPizza = new Pizza(true);
                vegPizza.addExtraToppings();
                vegPizza.addExtraCheese();
                vegPizza.takeAway();
                vegPizza.getBill();
                break;

            case 2:
                Pizza nonVegPizza = new Pizza(false);
                nonVegPizza.addExtraToppings();
                nonVegPizza.addExtraCheese();
                nonVegPizza.takeAway();
                nonVegPizza.getBill();
                break;

            case 3:
                DuluxPizza duluxVeg = new DuluxPizza(true);
                duluxVeg.takeAway();
                duluxVeg.getBill();
                break;

            case 4:
                DuluxPizza duluxNonVeg = new DuluxPizza(false);
                duluxNonVeg.takeAway();
                duluxNonVeg.getBill();
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}