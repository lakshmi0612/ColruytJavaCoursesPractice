package com.pluralsight.SessionScope;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {

    private final ShoppingCart shoppingCart;

    public CartService(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addProduct(String product) {
        shoppingCart.addProduct(product);
    }

    public void removeProduct(String product) {
        shoppingCart.removeProduct(product);
    }

    public List<String> getProducts() {
        return shoppingCart.getProducts();
    }

    public void clearCart() {
        shoppingCart.clearCart();
    }
}
