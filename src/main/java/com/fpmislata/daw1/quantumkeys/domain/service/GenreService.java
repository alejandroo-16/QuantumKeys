package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface GenreService {
    Genre findById(int id);
    Genre findByGenre(String name);
    List<Genre> findAll();
    List<Genre> findByProduct(Product product);
}
