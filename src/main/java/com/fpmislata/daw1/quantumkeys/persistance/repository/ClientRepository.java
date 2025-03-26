package com.fpmislata.daw1.quantumkeys.persistance.repository;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;

public interface ClientRepository {
    List<Client> findAllClients();
    Client findClientById(int id);
}
