package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.AdministratorService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.AdministratorServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.AdministratorDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.AdministratorDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.AdministratorRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.AdministratorRepositoryImpl;

public class AdministratorIoc {
    private static AdministratorService administratorService;
    private static AdministratorRepository administratorRepository;
    private static AdministratorDao administratorDao;

    public static AdministratorService createService() {
        if (administratorService == null) {
            administratorService = new AdministratorServiceImpl();
        }
        return administratorService;
    }

    public static AdministratorRepository createRepository() {
        if (administratorRepository == null) {
            administratorRepository = new AdministratorRepositoryImpl();
        }
        return administratorRepository;
    }

    public static AdministratorDao createDao() {
        if (administratorDao == null) {
            administratorDao = new AdministratorDaoImpl();
        }
        return administratorDao;
    }
}