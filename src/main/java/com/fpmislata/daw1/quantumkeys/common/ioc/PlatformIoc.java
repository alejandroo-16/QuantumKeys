package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.PlatformServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDAO;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.PlatformDAOImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.PlatformRepositoryImpl;

public class PlatformIoc {
    private static PlatformService platformService;
    private static PlatformRepository platformRepository;
    private static PlatformDAO platformDao;

    public static PlatformService createService() {
        if (platformService == null) {
            platformService = new PlatformServiceImpl(createRepository());
        }
        return platformService;
    }

    public static PlatformRepository createRepository() {
        if (platformRepository == null) {
            platformRepository = new PlatformRepositoryImpl(createDao());
        }
        return platformRepository;
    }

    public static PlatformDAO createDao() {
        if (platformDao == null) {
            platformDao = new PlatformDAOImpl();
        }
        return platformDao;
    }
}
