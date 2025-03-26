package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;

public interface ClientDao {
    List<Client> findAllClients();
    Client findClientById(int id);
}
