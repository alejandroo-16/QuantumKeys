package com.fpmislata.daw1.quantumkeys.domain.service.impl;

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

}
