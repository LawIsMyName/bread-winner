package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;

public abstract class Topping {


    private final String name;
    private final boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public abstract BigDecimal getPrice(int size);
}

