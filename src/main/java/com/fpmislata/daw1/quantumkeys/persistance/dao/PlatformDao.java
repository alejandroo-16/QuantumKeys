package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;

public interface PlatformDao {
    Platform findById(int id);
    Platform findByPlatform(String name);
    List<Platform> findByIdProduct(int id);
    List<Platform> findAllPlatforms();
}
