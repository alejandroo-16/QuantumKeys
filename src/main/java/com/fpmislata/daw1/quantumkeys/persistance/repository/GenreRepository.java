package com.fpmislata.daw1.quantumkeys.persistance.repository;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;

public interface GenreRepository {
    Genre findById(int id);
    Genre findByGenre(String name);
    List<Genre> findAll();
    List<Genre> findByProduct(int id);
}
