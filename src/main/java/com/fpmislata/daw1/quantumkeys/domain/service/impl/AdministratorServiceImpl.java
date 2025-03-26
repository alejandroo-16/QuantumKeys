package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;
import com.fpmislata.daw1.quantumkeys.domain.service.AdministratorService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.AdministratorRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.AdministratorRepositoryImpl;


public class AdministratorServiceImpl implements AdministratorService {
    private final AdministratorRepository administratorRepository;

    public AdministratorServiceImpl(){
        this.administratorRepository= new AdministratorRepositoryImpl();
    }

    @Override
    public Administrator findAdminById(int id) {
        return administratorRepository.findAdminById(id);
    }

    @Override
    public List<Administrator> findAllAdmins() {
        return administratorRepository.findAllAdmins();
    }

    
    

}
