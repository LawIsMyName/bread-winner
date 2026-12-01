package pluralsight.model;

import pluralsight.ui.Product;

public class Drink implements Product {

    private String size;
    private String flavor;

    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");


}
