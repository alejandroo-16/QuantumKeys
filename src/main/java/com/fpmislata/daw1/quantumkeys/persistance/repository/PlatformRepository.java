package com.fpmislata.daw1.quantumkeys.persistance.repository;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;

public interface PlatformRepository {

    public Platform findById(int id);
    public Platform findByPlatform(String name);
    public List<Platform> findByIdProduct(int id);
    public List<Platform> findAllPlatforms();
}
