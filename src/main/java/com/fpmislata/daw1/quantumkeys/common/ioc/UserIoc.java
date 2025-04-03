package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.UserService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.UserServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.UserDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.UserRepositoryImpl;

public class UserIoc {
    private static UserService userService;
    private static UserRepository userRepository;
    private static UserDao userDao;

    public static UserService createService() {
        if (userService == null) {
            userService = new UserServiceImpl(createRepository());
        }
        return userService;
    }

    public static UserRepository createRepository() {
        if (userRepository == null) {
            userRepository = new UserRepositoryImpl(createDao());
        }
        return userRepository;
    }

    public static UserDao createDao() {
        if (userDao == null) {
            userDao = new UserDaoImpl();
        }
        return userDao;
    }
}
