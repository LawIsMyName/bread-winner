package com.pluralsight.breadwinner.ui;

import com.pluralsight.breadwinner.data.ReceiptWriter;
import com.pluralsight.breadwinner.model.Chips;
import com.pluralsight.breadwinner.model.Drink;
import com.pluralsight.breadwinner.model.Order;
import com.pluralsight.breadwinner.model.PremiumTopping;
import com.pluralsight.breadwinner.model.Product;
import com.pluralsight.breadwinner.model.RegularTopping;
import com.pluralsight.breadwinner.model.Sandwich;
import com.pluralsight.breadwinner.model.WinnersBLT;
import com.pluralsight.breadwinner.model.WinnersPhilly;
import com.pluralsight.breadwinner.model.Topping;

import java.math.BigDecimal;
import java.util.Scanner;

public class UserInterface {

    private final Scanner scanner = new Scanner(System.in);
    private Order order;
    private BigDecimal sessionSales = BigDecimal.ZERO;

    private void displayWelcomeBanner() {

        String purple = "\u001B[95m";
        String reset = "\u001B[0m";

        System.out.println("""
                =================================================================================
                                                  WELCOME TO
                """);

        System.out.println(purple + """
                  ██████╗ ██████╗ ███████╗ █████╗ ██████╗ ██╗    ██╗██╗███╗   ██╗███╗   ██╗███████╗██████╗
                  ██╔══██╗██╔══██╗██╔════╝██╔══██╗██╔══██╗██║    ██║██║████╗  ██║████╗  ██║██╔════╝██╔══██╗
                  ██████╔╝██████╔╝█████╗  ███████║██║  ██║██║ █╗ ██║██║██╔██╗ ██║██╔██╗ ██║█████╗  ██████╔╝
                  ██╔══██╗██╔══██╗██╔══╝  ██╔══██║██║  ██║██║███╗██║██║██║╚██╗██║██║╚██╗██║██╔══╝  ██╔══██╗
                  ██████╔╝██║  ██║███████╗██║  ██║██████╔╝╚███╔███╔╝██║██║ ╚████║██║ ╚████║███████╗██║  ██║
                  ╚═════╝ ╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝╚═════╝  ╚══╝╚══╝ ╚═╝╚═╝  ╚═══╝╚═╝  ╚═══╝╚══════╝╚═╝  ╚═╝
                """ + reset);

        System.out.println("""
                =================================================================================
                                           GREATNESS BETWEEN TWO SLICES
                =================================================================================
                
                                            SANDWICHES | DRINKS | CHIPS
                
                                                    SYSTEM READY
                """);

        System.out.print("                            Press Enter to start your shift...");
        scanner.nextLine();
    }

    public void runHomeScreen() {

        displayWelcomeBanner();

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                 HOME SCREEN
                    =====================================================================
                    
                                             [1] New Order
                                             [0] Exit
                    
                    =====================================================================
                    """);

            System.out.printf("Sales this session: $%.2f%n%n", sessionSales);
            int choice = promptForInt("Select an option: ");

            switch (choice) {
                case 1 -> runOrderScreen();
                case 0 -> {
                    System.out.println("\nThank you for visiting Breadwinner!");
                    running = false;
                }
                default -> System.out.println("\nInvalid option. Please try again.");
            }
        }
    }

    private void runOrderScreen() {

        order = new Order();

        boolean ordering = true;

        while (ordering) {

            displayOrderItems();

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                 ORDER SCREEN
                    =====================================================================
                    
                                             [1] Add Sandwich
                                             [2] Add Drink
                                             [3] Add Chips
                                             [4] Checkout
                                             [5] Signature Sandwiches
                                             [0] Cancel Order
                    
                    =====================================================================
                    """);

            int choice = promptForInt("Select an option: ");

            switch (choice) {
                case 1 -> addSandwich();
                case 2 -> addDrink();
                case 3 -> addChips();
                case 4 -> {
                    if (checkout()) {
                        ordering = false;
                    }
                }
                case 5 -> addSignatureSandwich();
                case 0 -> {
                    order = null;
                    System.out.println("\nOrder canceled.");
                    ordering = false;
                }
                default -> System.out.println("\nInvalid option. Please try again.");
            }
        }
    }

    private void displayOrderItems() {

        System.out.println("\n========================== CURRENT ORDER ===========================");

        if (order.isEmpty()) {
            System.out.println("No items added yet.");
        } else {

            for (Product product : order.getProducts()) {
                System.out.printf("%s - $%.2f%n", product.getDescription(), product.getPrice());

            }
        }

        System.out.printf("%nCurrent total: $%.2f%n", order.getTotal());
        System.out.printf("Sales this session: $%.2f%n", sessionSales);
        System.out.println("=====================================================================");
    }

    private String selectBread() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                             SELECT BREAD
                =====================================================================
                
                                         [1] White
                                         [2] Wheat
                                         [3] Rye
                                         [4] Wrap
                
                =====================================================================
                """);

        int choice = promptForChoice("Select bread: ", 1, 4);

        return switch (choice) {
            case 1 -> "White";
            case 2 -> "Wheat";
            case 3 -> "Rye";
            case 4 -> "Wrap";
            default -> "";
        };
    }

    private int selectSandwichSize() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                             SELECT SIZE
                =====================================================================
                
                                         [1] 4 inch  - $5.50
                                         [2] 8 inch  - $7.00
                                         [3] 12 inch - $8.50
                
                =====================================================================
                """);

        int choice = promptForChoice("Select sandwich size: ", 1, 3);

        return switch (choice) {
            case 1 -> 4;
            case 2 -> 8;
            case 3 -> 12;
            default -> 0;
        };
    }

    private void addSandwich() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                            ADD SANDWICH
                =====================================================================
                """);

        String bread = selectBread();
        int size = selectSandwichSize();

        Sandwich sandwich = new Sandwich(bread, size);

        selectMeats(sandwich);
        selectCheeses(sandwich);
        selectRegularToppings(sandwich);
        selectSauces(sandwich, false);
        selectSides(sandwich);

        sandwich.setToasted(selectToasted());

        order.addProduct(sandwich);

        System.out.println("\nSandwich added successfully!");
        System.out.printf("Price: $%.2f%n", sandwich.getPrice());
    }

    private void addSignatureSandwich() {

        System.out.println("""
                
                ====================================================================================================
                                                       BREADWINNER
                                                  SIGNATURE SANDWICHES
                ====================================================================================================
                
                                              [1] Winner's BLT - $9.00
                                              [2] Winner's Philly - $10.50
                
                                              [0] Cancel
                
                ====================================================================================================
                """);

        int choice = promptForChoice("Select signature sandwich: ", 0, 2);

        if (choice == 0) {
            return;
        }

        Sandwich sandwich = switch (choice) {
            case 1 -> new WinnersBLT();
            case 2 -> new WinnersPhilly();
            default -> null;
        };

        if (sandwich == null) {
            return;
        }

        customizeSignatureSandwich(sandwich);
    }

    private void customizeSignatureSandwich(Sandwich sandwich) {

        while (true) {

            System.out.println("""
                    
                    ====================================================================================================
                                                           BREADWINNER
                                                     CUSTOMIZE SIGNATURE SANDWICH
                    ====================================================================================================
                    """);

            System.out.println(sandwich.getDescription());
            System.out.println("Toasted: " + (sandwich.isToasted() ? "Yes" : "No"));

            System.out.println("\nCurrent toppings:");

            for (Topping topping : sandwich.getToppings()) {
                String name = topping.getName();

                if (topping.isExtra()) {
                    name += " (Extra)";
                }

                System.out.printf("  - %-25s $%.2f%n", name, topping.getPrice(sandwich.getSize()));
            }

            System.out.printf("%nCurrent price: $%.2f%n", sandwich.getPrice());

            System.out.println("""
                    
                    ====================================================================================================
                    
                                                  [1] Add Meats
                                                  [2] Add Cheeses
                                                  [3] Add Regular Toppings
                                                  [4] Add Sauces
                                                  [5] Add Sides
                                                  [6] Remove Topping
                                                  [7] Change Toasted Option
                                                  [8] Confirm Sandwich
                    
                                                  [0] Cancel Sandwich
                    
                    ====================================================================================================
                    """);

            int choice = promptForChoice("Select an option: ", 0, 8);

            switch (choice) {
                case 1 -> selectMeats(sandwich);
                case 2 -> selectCheeses(sandwich);
                case 3 -> selectRegularToppings(sandwich);
                case 4 -> selectSauces(sandwich, false);
                case 5 -> selectSides(sandwich);
                case 6 -> removeSandwichTopping(sandwich);
                case 7 -> sandwich.setToasted(selectToasted());
                case 8 -> {
                    order.addProduct(sandwich);
                    System.out.println("\nSignature sandwich added successfully!");
                    System.out.printf("Price: $%.2f%n", sandwich.getPrice());
                    return;
                }
                case 0 -> {
                    System.out.println("\nSignature sandwich canceled.");
                    return;
                }
            }
        }
    }

    private void removeSandwichTopping(Sandwich sandwich) {

        if (sandwich.getToppings().isEmpty()) {
            System.out.println("\nThere are no toppings to remove.");
            return;
        }

        System.out.println("""
                
                ====================================================================================================
                                                       BREADWINNER
                                                     REMOVE TOPPING
                ====================================================================================================
                """);

        for (int i = 0; i < sandwich.getToppings().size(); i++) {

            Topping topping = sandwich.getToppings().get(i);
            String name = topping.getName();

            if (topping.isExtra()) {
                name += " (Extra)";
            }

            System.out.printf("[%d] %s%n", i + 1, name);
        }

        System.out.println("\n[0] Cancel");

        int choice = promptForChoice("Select topping to remove: ", 0, sandwich.getToppings().size());

        if (choice == 0) {
            return;
        }

        Topping topping = sandwich.getToppings().get(choice - 1);

        sandwich.removeTopping(topping);

        System.out.println("\n" + topping.getName() + " removed successfully!");
    }

    private void selectMeats(Sandwich sandwich) {

        while (true) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                 SELECT MEATS
                    =====================================================================
                    
                                             [1] Steak
                                             [2] Ham
                                             [3] Salami
                                             [4] Roast Beef
                                             [5] Chicken
                                             [6] Bacon
                    
                                             [0] Done
                    
                    =====================================================================
                    """);

            int choice = promptForChoice("Select meat: ", 0, 6);

            if (choice == 0) {
                return;
            }

            String meat = switch (choice) {
                case 1 -> "Steak";
                case 2 -> "Ham";
                case 3 -> "Salami";
                case 4 -> "Roast Beef";
                case 5 -> "Chicken";
                case 6 -> "Bacon";
                default -> "";
            };

            if (sandwich.hasTopping(meat)) {
                System.out.println("\n" + meat + " has already been added.");
                continue;
            }

            boolean extra = promptForYesNo("Extra " + meat + "? (Y/N): ");

            PremiumTopping topping = new PremiumTopping(meat, extra, "Meat");
            sandwich.addTopping(topping);

            System.out.println("\n" + meat + " added successfully!");
        }
    }

    private void selectCheeses(Sandwich sandwich) {

        while (true) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                SELECT CHEESES
                    =====================================================================
                    
                                             [1] American
                                             [2] Provolone
                                             [3] Cheddar
                                             [4] Swiss
                    
                                             [0] Done
                    
                    =====================================================================
                    """);

            int choice = promptForChoice("Select cheese: ", 0, 4);

            if (choice == 0) {
                return;
            }

            String cheese = switch (choice) {
                case 1 -> "American";
                case 2 -> "Provolone";
                case 3 -> "Cheddar";
                case 4 -> "Swiss";
                default -> "";
            };

            if (sandwich.hasTopping(cheese)) {
                System.out.println("\n" + cheese + " has already been added.");
                continue;
            }

            boolean extra = promptForYesNo("Extra " + cheese + "? (Y/N): ");

            PremiumTopping topping = new PremiumTopping(cheese, extra, "Cheese");
            sandwich.addTopping(topping);

            System.out.println("\n" + cheese + " added successfully!");
        }
    }

    private void selectRegularToppings(Sandwich sandwich) {

        while (true) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                SELECT TOPPINGS
                    =====================================================================
                    
                                             [1] Lettuce
                                             [2] Peppers
                                             [3] Onions
                                             [4] Tomatoes
                                             [5] Jalapenos
                                             [6] Cucumbers
                                             [7] Pickles
                                             [8] Guacamole
                                             [9] Mushrooms
                    
                                             [0] Done
                    
                    =====================================================================
                    """);

            int choice = promptForChoice("Select topping: ", 0, 9);

            if (choice == 0) {
                return;
            }

            String topping = switch (choice) {
                case 1 -> "Lettuce";
                case 2 -> "Peppers";
                case 3 -> "Onions";
                case 4 -> "Tomatoes";
                case 5 -> "Jalapenos";
                case 6 -> "Cucumbers";
                case 7 -> "Pickles";
                case 8 -> "Guacamole";
                case 9 -> "Mushrooms";
                default -> "";
            };

            if (sandwich.hasTopping(topping)) {
                System.out.println("\n" + topping + " has already been added.");
                continue;
            }

            sandwich.addTopping(new RegularTopping(topping));

            System.out.println("\n" + topping + " added successfully!");
        }
    }

    private void selectSides(Sandwich sandwich) {

        while (true) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                               SELECT FREE SIDES
                    =====================================================================
                    
                                             [1] Au Jus
                                             [2] Sauce on the side
                    
                                             [0] Done
                    
                    =====================================================================
                    """);

            int choice = promptForChoice("Select side: ", 0, 2);

            switch (choice) {
                case 1 -> {
                    if (sandwich.hasTopping("Au Jus")) {
                        System.out.println("\nAu Jus has already been added.");
                    } else {
                        sandwich.addTopping(new RegularTopping("Au Jus"));
                        System.out.println("\nAu Jus added successfully!");
                    }
                }
                case 2 -> selectSauces(sandwich, true);
                case 0 -> {
                    return;
                }
            }

        }
    }

    private void selectSauces(Sandwich sandwich, boolean onTheSide) {

        while (true) {

            System.out.println("""
                    
                    =====================================================================
                                                 BREADWINNER
                                                 SELECT SAUCES
                    =====================================================================
                    
                                             [1] Mayo
                                             [2] Mustard
                                             [3] Ketchup
                                             [4] Italian
                                             [5] Thousand Island
                                             [6] Vinaigrette
                    
                                             [0] Done
                    
                    =====================================================================
                    """);

            int choice = promptForChoice("Select sauce: ", 0, 6);

            if (choice == 0) {
                return;
            }

            String sauce = switch (choice) {
                case 1 -> "Mayo";
                case 2 -> "Mustard";
                case 3 -> "Ketchup";
                case 4 -> "Italian";
                case 5 -> "Thousand Island";
                case 6 -> "Vinaigrette";
                default -> "";
            };

            if (onTheSide) {
                sauce += " (On the Side)";
            }

            if (sandwich.hasTopping(sauce)) {
                System.out.println("\n" + sauce + " has already been added.");
                continue;
            }

            sandwich.addTopping(new RegularTopping(sauce));

            System.out.println("\n" + sauce + " added successfully!");
        }
    }

    private boolean selectToasted() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                            TOAST SANDWICH
                =====================================================================
                
                                 Would you like your sandwich toasted?
                
                                         [Y] Yes
                                         [N] No
                
                =====================================================================
                """);

        return promptForYesNo("Select an option: ");
    }

    private void addDrink() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                              ADD DRINK
                =====================================================================
                
                                         [1] Small  - $2.00
                                         [2] Medium - $2.50
                                         [3] Large  - $3.00
                
                =====================================================================
                """);

        int choice = promptForChoice("Select drink size: ", 1, 3);

        String size = switch (choice) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "";
        };

        String flavor = selectDrinkFlavor();

        Drink drink = new Drink(size, flavor);
        order.addProduct(drink);

        System.out.println("\nDrink added successfully!");
        System.out.println("Price: $" + drink.getPrice());
    }

    private String selectDrinkFlavor() {

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                          SELECT DRINK FLAVOR
                =====================================================================
                
                                         [1] Coca-Cola
                                         [2] Diet Coke
                                         [3] Sprite
                                         [4] Dr Pepper
                                         [5] Fanta
                                         [6] 7UP
                                         [7] Root Beer
                                         [8] Lemonade
                
                =====================================================================
                """);

        int choice = promptForChoice("Select drink flavor: ", 1, 8);

        return switch (choice) {
            case 1 -> "Coca-Cola";
            case 2 -> "Diet Coke";
            case 3 -> "Sprite";
            case 4 -> "Dr Pepper";
            case 5 -> "Fanta";
            case 6 -> "7UP";
            case 7 -> "Root Beer";
            case 8 -> "Lemonade";
            default -> "";
        };
    }

    private void addChips() {

        System.out.println("""
                =====================================================================
                                      BREADWINNER
                                        ADD CHIPS
                =====================================================================
                
                [1] Original
                [2] BBQ
                [3] Sour Cream & Onion
                [4] Salt & Vinegar
                [5] Cheddar
                
                [0] Cancel
                
                =====================================================================
                """);

        int choice = promptForChoice("Select chip type: ", 0, 5);

        if (choice == 0) {
            return;
        }

        String type = switch (choice) {
            case 1 -> "Original";
            case 2 -> "BBQ";
            case 3 -> "Sour Cream & Onion";
            case 4 -> "Salt & Vinegar";
            case 5 -> "Cheddar";
            default -> "";
        };

        Chips chips = new Chips(type);
        order.addProduct(chips);

        System.out.println(chips.getDescription() + " added to order.");
    }

    private boolean checkout() {

        if (order.isEmpty()) {
            System.out.println("\nCannot checkout with an empty order.");
            return false;
        }

        System.out.println("""
                
                =====================================================================
                                             BREADWINNER
                                            CHECKOUT SCREEN
                =====================================================================
                """);

        System.out.println(order.getOrderSummary());

        System.out.println("""
                =====================================================================
                
                                         [1] Confirm Order
                                         [0] Cancel Order
                
                =====================================================================
                """);

        int choice = promptForChoice("Select an option: ", 0, 1);

        switch (choice) {
            case 1 -> {

                ReceiptWriter receiptWriter = new ReceiptWriter();

                if (receiptWriter.saveReceipt(order)) {

                    sessionSales = sessionSales.add(order.getTotal());

                    System.out.println("\nThank you for your order!");
                    order = null;
                    return true;
                }

                return false;
            }

            case 0 -> {
                order = null;
                System.out.println("\nOrder canceled.");
                return true;
            }

            default -> {
                return false;
            }
        }
    }

    // --------------------------------------------------- input helpers

    private String promptForString(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            boolean hasNumber = false;

            for (int i = 0; i < input.length(); i++) {
                char character = input.charAt(i);

                if (character >= '0' && character <= '9') {
                    hasNumber = true;
                    break;
                }
            }

            if (input.isBlank()) {
                System.out.println("Input cannot be empty.");
            } else if (input.contains("|")) {
                System.out.println("Input cannot contain the pipe character (|).");
            } else if (hasNumber) {
                System.out.println("Input cannot contain numbers.");
            } else {
                return input;
            }
        }
    }

    private int promptForInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private boolean promptForYesNo(String prompt) {

        while (true) {

            String answer = promptForString(prompt);

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }

    private int promptForChoice(String prompt, int min, int max) {

        while (true) {

            int choice = promptForInt(prompt);

            if (choice >= min && choice <= max) {
                return choice;
            }

            System.out.println("Invalid option. Please try again.");
        }
    }
}

