package com.fpmislata.daw1.quantumkeys.domain.entity;

public class ItemCart {
    private Product product;
    private Cart cart;
    private double quantity;

    public ItemCart() {
    }

    public ItemCart(Product product, Cart cart, double quantity) {
        this.product = product;
        this.cart = cart;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ItemCart [product=" + product + ", cart=" + cart + ", quantity=" + quantity + "]";
    }
}
