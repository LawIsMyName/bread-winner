package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;

public class Drink implements Product {

    private final String size;
    private final String flavor;

    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size.toLowerCase()) {
            case "small" -> SMALL_PRICE;
            case "medium" -> MEDIUM_PRICE;
            case "large" -> LARGE_PRICE;
            default -> BigDecimal.ZERO;
        };
    }

    @Override
    public String getDescription() {
        return size + " " + flavor;
    }
}
