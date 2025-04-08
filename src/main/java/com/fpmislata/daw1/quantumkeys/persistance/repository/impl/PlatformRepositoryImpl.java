package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;

public class PlatformRepositoryImpl implements PlatformRepository {
    private final PlatformDao platformDAO;

    public PlatformRepositoryImpl(PlatformDao platformDAO) {
        this.platformDAO = platformDAO;
    }

    @Override
    public Platform findById(int id) {
        return platformDAO.findById(id);
    }

    @Override
    public List<Platform> findByIdProduct(int id) {
        return platformDAO.findByIdProduct(id);
    }

    @Override
    public List<Platform> findAllPlatforms() {
        return platformDAO.findAllPlatforms();
    }

    @Override
    public Platform findByPlatform(String name) {
        return platformDAO.findByPlatform(name);
    }
}
