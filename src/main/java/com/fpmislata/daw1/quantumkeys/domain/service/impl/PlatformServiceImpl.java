package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;

public class PlatformServiceImpl implements PlatformService {

    private final PlatformRepository platformRepository;

    public PlatformServiceImpl(PlatformRepository platformRepository) {
        this.platformRepository = platformRepository;
    }

    @Override
    public Platform findById(int id) {
        return platformRepository.findById(id);
    }

    @Override
    public List<Platform> findByIdProduct(int id) {
        return platformRepository.findByIdProduct(id);
    }

    @Override
    public List<Platform> findAllPlatforms() {
        return platformRepository.findAllPlatforms();
    }

    @Override
    public Platform findByPlatform(String name) {
        return platformRepository.findByPlatform(name.toLowerCase());
    }

}
