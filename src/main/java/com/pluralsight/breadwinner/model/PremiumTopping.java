package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;

public class PremiumTopping extends Topping {

    private final String type;

    private static final BigDecimal SMALL_MEAT_PRICE = new BigDecimal("1.00");
    private static final BigDecimal MEDIUM_MEAT_PRICE = new BigDecimal("2.00");
    private static final BigDecimal LARGE_MEAT_PRICE = new BigDecimal("3.00");

    private static final BigDecimal SMALL_EXTRA_MEAT_PRICE = new BigDecimal("0.50");
    private static final BigDecimal MEDIUM_EXTRA_MEAT_PRICE = new BigDecimal("1.00");
    private static final BigDecimal LARGE_EXTRA_MEAT_PRICE = new BigDecimal("1.50");

    private static final BigDecimal SMALL_CHEESE_PRICE = new BigDecimal("0.75");
    private static final BigDecimal MEDIUM_CHEESE_PRICE = new BigDecimal("1.50");
    private static final BigDecimal LARGE_CHEESE_PRICE = new BigDecimal("2.25");

    private static final BigDecimal SMALL_EXTRA_CHEESE_PRICE = new BigDecimal("0.30");
    private static final BigDecimal MEDIUM_EXTRA_CHEESE_PRICE = new BigDecimal("0.60");
    private static final BigDecimal LARGE_EXTRA_CHEESE_PRICE = new BigDecimal("0.90");

    public PremiumTopping(String name, boolean extra, String type) {
        super(name, extra);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public BigDecimal getPrice(int size) {

        if (type.equalsIgnoreCase("meat")) {
            return getMeatPrice(size);
        }

        if (type.equalsIgnoreCase("cheese")) {
            return getCheesePrice(size);
        }

        return BigDecimal.ZERO;
    }

    private BigDecimal getMeatPrice(int size) {
        return switch (size) {
            case 4 -> isExtra() ? SMALL_MEAT_PRICE.add(SMALL_EXTRA_MEAT_PRICE) : SMALL_MEAT_PRICE;
            case 8 -> isExtra() ? MEDIUM_MEAT_PRICE.add(MEDIUM_EXTRA_MEAT_PRICE) : MEDIUM_MEAT_PRICE;
            case 12 -> isExtra() ? LARGE_MEAT_PRICE.add(LARGE_EXTRA_MEAT_PRICE) : LARGE_MEAT_PRICE;
            default -> BigDecimal.ZERO;
        };
    }

    private BigDecimal getCheesePrice(int size) {
        return switch (size) {
            case 4 -> isExtra() ? SMALL_CHEESE_PRICE.add(SMALL_EXTRA_CHEESE_PRICE) : SMALL_CHEESE_PRICE;
            case 8 -> isExtra() ? MEDIUM_CHEESE_PRICE.add(MEDIUM_EXTRA_CHEESE_PRICE) : MEDIUM_CHEESE_PRICE;
            case 12 -> isExtra() ? LARGE_CHEESE_PRICE.add(LARGE_EXTRA_CHEESE_PRICE) : LARGE_CHEESE_PRICE;
            default -> BigDecimal.ZERO;
        };
    }
}


