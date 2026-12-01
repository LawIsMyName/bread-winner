package pluralsight.model;

import pluralsight.ui.Product;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {

    private ArrayList<Product> products;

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

    public boolean isEmpty() {
        return products.isEmpty();
    }
}



