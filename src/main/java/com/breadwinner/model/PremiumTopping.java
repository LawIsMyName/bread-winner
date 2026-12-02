package com.breadwinner.model;

import java.math.BigDecimal;

public class PremiumTopping extends Topping {

    private final String type;

    private static final BigDecimal MEAT_4 = new BigDecimal("1.00");
    private static final BigDecimal MEAT_8 = new BigDecimal("2.00");
    private static final BigDecimal MEAT_12 = new BigDecimal("3.00");

    private static final BigDecimal EXTRA_MEAT_4 = new BigDecimal("0.50");
    private static final BigDecimal EXTRA_MEAT_8 = new BigDecimal("1.00");
    private static final BigDecimal EXTRA_MEAT_12 = new BigDecimal("1.50");

    private static final BigDecimal CHEESE_4 = new BigDecimal("0.75");
    private static final BigDecimal CHEESE_8 = new BigDecimal("1.50");
    private static final BigDecimal CHEESE_12 = new BigDecimal("2.25");

    private static final BigDecimal EXTRA_CHEESE_4 = new BigDecimal("0.30");
    private static final BigDecimal EXTRA_CHEESE_8 = new BigDecimal("0.60");
    private static final BigDecimal EXTRA_CHEESE_12 = new BigDecimal("0.90");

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
            case 4 -> isExtra() ? MEAT_4.add(EXTRA_MEAT_4) : MEAT_4;
            case 8 -> isExtra() ? MEAT_8.add(EXTRA_MEAT_8) : MEAT_8;
            case 12 -> isExtra() ? MEAT_12.add(EXTRA_MEAT_12) : MEAT_12;
            default -> BigDecimal.ZERO;
        };
    }

    private BigDecimal getCheesePrice(int size) {

        return switch (size) {
            case 4 -> isExtra() ? CHEESE_4.add(EXTRA_CHEESE_4) : CHEESE_4;
            case 8 -> isExtra() ? CHEESE_8.add(EXTRA_CHEESE_8) : CHEESE_8;
            case 12 -> isExtra() ? CHEESE_12.add(EXTRA_CHEESE_12) : CHEESE_12;
            default -> BigDecimal.ZERO;
        };
    }
}


