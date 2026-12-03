package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich  implements Product {

    private final String bread;
    private final int size;
    private boolean toasted;
    private final  ArrayList<Topping> toppings;

    private static final BigDecimal SMALL_PRICE = new BigDecimal("5.50");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("7.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("8.50");

    public Sandwich(String bread, int size) {
        this.bread = bread;
        this.size = size;
        this.toasted = false;
        this.toppings = new ArrayList<>();
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public String getBread() {
        return bread;
    }

    public int getSize() {
        return size;
    }

    public boolean isToasted() {
        return toasted;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public boolean hasTopping(String name) {

        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public void addTopping(Topping topping) {
        if (!hasTopping(topping.getName())) {
            toppings.add(topping);
        }
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    private BigDecimal getBasePrice() {

        return switch (size) {
            case 4 -> SMALL_PRICE;
            case 8 -> MEDIUM_PRICE;
            case 12 -> LARGE_PRICE;
            default -> BigDecimal.ZERO;
        };
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total = getBasePrice();

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }

        return total;
    }

    @Override
    public String getDescription() {
        return size + "\" Sandwich on " + bread;
    }
}
