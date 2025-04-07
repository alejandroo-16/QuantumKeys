package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;

public interface GenreDao {
    Genre findById(int id);
    Genre findByGenre(String name);
    List<Genre> findAll();
    List<Genre> findByProduct(int id);
}
