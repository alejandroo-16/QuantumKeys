package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;

public interface ClientService {
    Client findClientById (int id);
    List<Client> findAllClients();
}
