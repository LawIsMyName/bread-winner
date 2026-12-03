package com.pluralsight.breadwinner.model;

public class WinnersPhilly extends Sandwich {

    public WinnersPhilly() {
        super("White", 8);

        addTopping(new PremiumTopping("Steak", false, "Meat"));
        addTopping(new PremiumTopping("Provolone", false, "Cheese"));
        addTopping(new RegularTopping("Peppers"));
        addTopping(new RegularTopping("Onions"));

        setToasted(true);
    }

    @Override
    public String getDescription() {
        return "Philly Cheesesteak - " + super.getDescription();
    }
}

