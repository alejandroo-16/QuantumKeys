package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.util.List;

public class Cart {
    private List<ItemCart> items;
    private int cartId;
    private double totalPrice;
    private double totalProducts;

    public Cart() {

    }

    public Cart(List<ItemCart> items, int cartId, double totalPrice, double totalProducts) {
        this.items = items;
        this.cartId = cartId;
        this.totalPrice = totalPrice;
        this.totalProducts = totalProducts;
    }

    public List<ItemCart> getItems() {
        return items;
    }

    public void setItems(List<ItemCart> items) {
        this.items = items;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(double totalProducts) {
        this.totalProducts = totalProducts;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "items=" + items +
                ", cartId=" + cartId +
                ", totalPrice=" + totalPrice +
                ", totalProducts=" + totalProducts +
                '}';
    }
}
