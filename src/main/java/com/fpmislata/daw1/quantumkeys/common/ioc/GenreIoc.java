package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.GenreService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.GenreServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.GenreRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.GenreRepositoryImpl;

public class GenreIoc {
    private static GenreService genreService;
    private static GenreRepository genreRepository;
    private static GenreDao genreDao;

    public static GenreService creatService() {
        if (genreService == null) {
            genreService = new GenreServiceImpl(creaRepository());
        }
        return genreService;
    }

    public static GenreRepository creaRepository() {
        if (genreRepository == null) {
            genreRepository = new GenreRepositoryImpl(createDao());
        }
        return genreRepository;
    }

    public static GenreDao createDao() {
        if (genreDao == null) {
            genreDao = new GenreDaoImpl();
        }
        return genreDao;
    }
}
