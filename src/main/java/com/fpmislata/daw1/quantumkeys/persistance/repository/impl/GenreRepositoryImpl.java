package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.GenreRepository;

public class GenreRepositoryImpl implements GenreRepository {
    private final GenreDao genreDao;

    public GenreRepositoryImpl() {
        this.genreDao = new GenreDaoImpl();
    }

    @Override
    public Genre findById(int id) {
        return genreDao.findById(id);
    }

    @Override
    public List<Genre> findAll() {
        return genreDao.findAll();
    }

    @Override
    public List<Genre> findByProduct(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'findByProduct'");
    }

}
