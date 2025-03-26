package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;
import com.fpmislata.daw1.quantumkeys.domain.service.ClientService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ClientRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ClientRepositoryImpl;

public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;

    
    public ClientServiceImpl() {
        this.clientRepository = new ClientRepositoryImpl();
    }

    @Override
    public List<Client> findAllClients() {
        return clientRepository.findAllClients();
    }

    @Override
    public Client findClientById(int id) {
        return clientRepository.findClientById(id);
    }

    
}
