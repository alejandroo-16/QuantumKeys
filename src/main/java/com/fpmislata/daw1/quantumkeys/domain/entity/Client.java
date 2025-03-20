package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.time.LocalDate;

public class Client extends User {
    private Cart cart;

    public Client(){

    }

    public Client(int id, String name, String firstName, String secondName, String userName, String email,
            String password, String country, String profilePicture, LocalDate birthdate, Cart cart) {
        super(id, name, firstName, secondName, userName, email, password, country, profilePicture, birthdate);
        this.cart = cart;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    @Override
    public String toString() {
        return "Client{" +
                "cart=" + cart +
                '}';
    }
}
