package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDAO;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;

public class PlatformRepositoryImpl implements PlatformRepository {
    private final PlatformDAO platformDAO;

    public PlatformRepositoryImpl(PlatformDAO platformDAO) {
        this.platformDAO = platformDAO;
    }

    @Override
    public Platform findById(int id) {
        return platformDAO.findById(id);
    }

    @Override
    public List<Platform> findByProduct(int id) {
        return platformDAO.findByProduct(id);
    }
}
