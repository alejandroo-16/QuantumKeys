package com.fpmislata.daw1.quantumkeys.domain.entity;

public class Cart {
    private int cartId;
    private double total_price;
    private double total_products;

    public Cart() {

    }

    public Cart(int cartId, double total_price, double total_products) {
        this.cartId = cartId;
        this.total_price = total_price;
        this.total_products = total_products;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public double getTotal_products() {
        return total_products;
    }

    public void setTotal_products(double total_products) {
        this.total_products = total_products;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cartId=" + cartId +
                ", total_price=" + total_price +
                ", total_products=" + total_products +
                '}';
    }
}
