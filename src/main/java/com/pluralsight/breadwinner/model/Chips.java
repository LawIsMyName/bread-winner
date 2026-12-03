package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;

public class Chips implements Product {

    private final String type;

    private static final BigDecimal PRICE = new BigDecimal("1.50");

    public Chips(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }

    @Override
    public String getDescription() {
        return type + " Chips";
    }
}

