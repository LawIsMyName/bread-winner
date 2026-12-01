package com.breadwinner;

import com.breadwinner.model.*;
import pluralsight.model.*;

public class Program {
    public static void main(String[] args) {
        Sandwich sandwich = new Sandwich("White", 8, true);

        sandwich.addTopping(new PremiumTopping("Steak", true, "Meat"));
        sandwich.addTopping(new PremiumTopping("Provolone", false, "Cheese"));
        sandwich.addTopping(new RegularTopping("Lettuce"));
        sandwich.addTopping(new RegularTopping("Tomatoes"));
        sandwich.addTopping(new RegularTopping("Mayo"));

        Drink drink = new Drink("Medium", "Sprite");
        Chips chips = new Chips("Doritos");

        Order order = new Order();

        order.addProduct(sandwich);
        order.addProduct(drink);
        order.addProduct(chips);

        System.out.println("Sandwich: $" + sandwich.getPrice());
        System.out.println("Drink: $" + drink.getPrice());
        System.out.println("Chips: $" + chips.getPrice());
        System.out.println("Order total: $" + order.getTotal());
    }
}
