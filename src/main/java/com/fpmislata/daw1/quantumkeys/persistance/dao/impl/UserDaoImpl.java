package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.UserRowMapper;

public class UserDaoImpl implements UserDao{
    private UserRowMapper userRowMapper;

    public UserDaoImpl() {
        this.userRowMapper = new UserRowMapper();
    }

    @Override
    public User findById(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public User findByUsername(String username) {
        throw new UnsupportedOperationException("Unimplemented method 'findByUsername'");
    }

    @Override
    public User findByEmail(String email) {
        throw new UnsupportedOperationException("Unimplemented method 'findByEmail'");
    }

    @Override
    public User createUser(User user) {
        throw new UnsupportedOperationException("Unimplemented method 'findByEmail'");
    }

    @Override
    public void deleteUser(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'findByEmail'");
    }
    
}
