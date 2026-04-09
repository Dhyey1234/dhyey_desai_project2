package com.example.dhyey_desai_project2;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<Product> cartList;

    private CartManager() {
        cartList = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addProduct(Product product) {
        // Check if the product already exists in the cart
        for (Product p : cartList) {
            if (p.getName().equals(product.getName())) {
                p.setQuantity(p.getQuantity() + product.getQuantity());
                return;
            }
        }
        cartList.add(product);
    }

    public List<Product> getCartList() {
        return cartList;
    }

    public void removeProduct(Product product) {
        cartList.remove(product);
    }

    public void clearCart() {
        cartList.clear();
    }
}

