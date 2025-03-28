package com.fpmislata.daw1.quantumkeys.domain.entity;

public class Genre {
    private int id;
    private String name;

    public Genre() {
    }

    public Genre(int id, String GenreName) {
        this.id = id;
        this.name = GenreName;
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

    public void setName(String GenreName) {
        this.name = GenreName;
    }

    @Override
    public String toString() {
        return "Genero{" +
                "id=" + id +
                ", GenreName='" + name + '\'' +
                '}';
    }
}
