package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Client;

import java.util.List;

public interface ClientService {
    void findClientById (int id);
    List<Client> findAll();
}
