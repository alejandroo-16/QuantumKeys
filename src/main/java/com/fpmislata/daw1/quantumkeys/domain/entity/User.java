package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.time.LocalDate;

public class User {
    private int id;
    private String name, lastName, secondLastName, userName, email, password, country, profilePicture;
    private LocalDate birthdate;

    public User() {

    }

    public User(int id, String name, String lastName, String secondLastName, String userName, String email,
            String password, String country, String profilePicture, LocalDate birthdate) {

        this.id = id;
        this.name = name;
        this.lastName = lastName; // Al ser String, se le puede pasar null a la hora de instanciar objeto
        this.secondLastName = secondLastName; // Al ser String, se le puede pasar null a la hora de instanciar objeto
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.country = country;
        this.profilePicture = profilePicture; // Al ser String, se le puede pasar null a la hora de instanciar objeto
        this.birthdate = birthdate;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.matches(".*\\d.*")) {
            this.name = name;
        }
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password.length() >= 14 && password.length() <= 30) {
            this.password = password;
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", secondLastName='" + secondLastName + '\'' +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", country='" + country + '\'' +
                ", profilePicture='" + profilePicture + '\'' +
                ", birthdate=" + birthdate +
                '}';
    }
}
