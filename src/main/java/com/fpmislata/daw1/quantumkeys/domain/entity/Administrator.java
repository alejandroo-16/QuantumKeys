package com.fpmislata.daw1.quantumkeys.domain.entity;


import java.time.LocalDate;
import java.util.List;

public class Administrator extends User{
    private List<Product> products;

    public Administrator() {

    }


    public Administrator(int id, String name, String lastName, String secondLastName, String userName, String email, String password, String country, String profilePicture, LocalDate birthdate, List<Product> products) {
        super(id, name, lastName, secondLastName, userName, email, password, country, profilePicture, birthdate);
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "Administrator{" +
                "products=" + products +
                '}';
    }
}
