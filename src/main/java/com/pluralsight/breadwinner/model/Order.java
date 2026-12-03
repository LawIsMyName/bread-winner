package com.pluralsight.breadwinner.model;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {

    private final  ArrayList<Product> products;

    public Order() {
        this.products = new ArrayList<>();
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products) {
            total = total.add(product.getPrice());
        }

        return total;
    }

    public String getOrderSummary() {

        StringBuilder summary = new StringBuilder();

        for (Product product : products) {

            summary.append(String.format("%s - $%.2f%n", product.getDescription(), product.getPrice()));

            if (product instanceof Sandwich sandwich) {
                appendSandwichDetails(summary, sandwich);
            }

            summary.append("\n");
        }

        summary.append(String.format("Order total: $%.2f%n", getTotal()));

        return summary.toString();
    }

    private void appendSandwichDetails(StringBuilder summary, Sandwich sandwich) {

        summary.append("  Toasted: ").append(sandwich.isToasted() ? "Yes" : "No").append("\n");

        for (Topping topping : sandwich.getToppings()) {

            String name = topping.getName();

            if (topping.isExtra()) {
                name += " (Extra)";
            }

            summary.append(String.format("  - %s: $%.2f%n", name, topping.getPrice(sandwich.getSize())));
        }
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }
}



