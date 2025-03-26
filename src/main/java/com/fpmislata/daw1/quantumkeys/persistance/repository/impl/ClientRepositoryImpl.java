package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ClientRepository;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ClientDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ClientDaoImpl;


public class ClientRepositoryImpl implements ClientRepository{
    private final ClientDao clientDao;

    public ClientRepositoryImpl(){
        this.clientDao=new ClientDaoImpl();
    }

    @Override
    public List<Client> findAllClients() {
        return clientDao.findAllClients();
    }

    @Override
    public Client findClientById(int id) {
        return clientDao.findClientById(id);
    }



}
