package com.fpmislata.daw1.quantumkeys.domain.entity;

public class Platform {
    private int id;
    private String name;
    private String platformPicture;


    public Platform() {
    }

    public Platform(int id, String name, String platformPicture) {
        this.id = id;
        this.name = name;
        this.platformPicture = platformPicture;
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
        this.name = name;
    }
    
    public String getPlatformPicture() {
        return platformPicture;
    }

    public void setPlatformPicture(String platformPicture) {
        this.platformPicture = platformPicture;
    }
    
    @Override
    public String toString() {
        return "Platform{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

}
