package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.time.LocalDate;
import java.util.Objects;

public class User {
    private int id_user;
    private String person_name, first_name, last_name, username, email, user_password, country, profile_picture,gender,confirm_password;
    private LocalDate birthdate;

    public User() {

    }

    

    public User(int id_user, String person_name, String first_name, String last_name, String username, String email,
            String user_password, String country, String profile_picture, LocalDate birthdate, String gender,String confirm_password) {
        this.id_user = id_user;
        this.person_name = person_name;
        this.first_name = first_name;
        this.last_name = last_name;
        this.username = username;
        this.email = email;
        this.user_password = user_password;
        this.confirm_password = confirm_password;
        this.country = country;
        this.profile_picture = profile_picture;
        this.birthdate = birthdate;
        this.gender = gender;
    }



    public int getId_user() {
        return id_user;
    }

    public void setId(int id_user) {
        this.id_user = id_user;
    }

    public void setPerson_name(String person_name) {
        if (!person_name.matches(".*\\d.*")) {
            this.person_name = person_name;
        }
    }

    public String getPerson_name() {
        return person_name;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUser_password() {
        return user_password;
    }

    public void setUser_password(String user_password) {
        if (user_password.startsWith("$2a$") || (user_password.length() >= 8 && user_password.length() <= 30)) {
            this.user_password = user_password;
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProfile_picture() {
        return profile_picture;
    }

    public void setProfile_picture(String profile_picture) {
        this.profile_picture = profile_picture;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }
    
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getConfirm_password() {
        return confirm_password;
    }

    public void setConfirm_password(String confirm_password) {
        this.confirm_password = confirm_password;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id_user == user.id_user && Objects.equals(person_name, user.person_name) && Objects.equals(first_name, user.first_name) && Objects.equals(last_name, user.last_name) && Objects.equals(username, user.username) && Objects.equals(email, user.email) && Objects.equals(user_password, user.user_password) && Objects.equals(country, user.country) && Objects.equals(profile_picture, user.profile_picture) && Objects.equals(birthdate, user.birthdate);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id_user +
                ", name='" + person_name + '\'' +
                ", lastName='" + first_name + '\'' +
                ", secondLastName='" + last_name + '\'' +
                ", userName='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + user_password + '\'' +
                ", country='" + country + '\'' +
                ", profilePicture='" + profile_picture + '\'' +
                ", birthdate=" + birthdate +
                '}';
    }

}
