package com.pluralsight.breadwinner.model;

public class WinnersBLT extends Sandwich{

    public WinnersBLT() {
        super("White", 8);

        addTopping(new PremiumTopping("Bacon", false, "Meat"));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Mayo"));

        setToasted(true);
    }

    @Override
    public String getDescription() {
        return "Classic BLT - " + super.getDescription();
    }
}

