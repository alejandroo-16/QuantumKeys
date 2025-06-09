package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {
    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public User findById(int id) {
        return userDao.findById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public User createUser(User user) {
        return userDao.createUser(user);
    }

    @Override
    public boolean deleteUser(int id) {
        return userDao.deleteUser(id);
    }

    @Override
    public User verifyCredentials(String username, String user_password) {
        return userDao.verifyCredentials(username, user_password);
    }

    @Override
    public void updateUser(User user) {
        userDao.updateUser(user);
    }

}
