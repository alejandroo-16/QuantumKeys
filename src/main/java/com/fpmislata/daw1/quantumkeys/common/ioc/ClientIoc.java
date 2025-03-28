package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.ClientService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.ClientServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ClientDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ClientDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ClientRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ClientRepositoryImpl;

public class ClientIoc {
    private static ClientService clientService;
    private static ClientRepository clientRepository;
    private static ClientDao clientDao;

    public static ClientService createService() {
        if (clientService == null) {
            clientService = new ClientServiceImpl();
        }
        return clientService;
    }

    public static ClientRepository createRepository() {
        if (clientRepository == null) {
            clientRepository = new ClientRepositoryImpl();
        }
        return clientRepository;
    }

    public static ClientDao createDao() {
        if (clientDao == null) {
            clientDao = new ClientDaoImpl();
        }
        return clientDao;
    }
}