package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;

public interface PlatformService {
    public Platform findById(int id);
    public List<Platform> findByProduct(int id);
}
