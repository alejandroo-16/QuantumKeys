package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.UserRowMapper;

public class UserDaoImpl implements UserDao{
    private final Connection dataBaseConnection;
    private UserRowMapper userRowMapper;

    public UserDaoImpl() {
        this.userRowMapper = new UserRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance("normal").getConnection();
    }

    @Override
    public User findById(int id) {
        User user = null;
        String query = "SELECT * FROM app_user WHERE id_user = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    user = userRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findByUsername(String username) {
        User user = null;
        String query = "SELECT * FROM app_user WHERE username = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    user = userRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findByEmail(String email) {
        User user = null;
        String query = "SELECT * FROM app_user WHERE email = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, email);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    user = userRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User createUser(User user) {
        String query = "INSERT INTO app_user (person_name, last_name, second_last_name, username, email, user_password, country, profile_picture, birthdate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getLastName());
            preparedStatement.setString(3, user.getSecondLastName());
            preparedStatement.setString(4, user.getUserName());
            preparedStatement.setString(5, user.getEmail());
            preparedStatement.setString(6, user.getPassword());
            preparedStatement.setString(7, user.getCountry());
            preparedStatement.setString(8, user.getProfilePicture());
            preparedStatement.setDate(9, java.sql.Date.valueOf(user.getBirthdate()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;

    }

    @Override
    public void deleteUser(int id) {
        String query = "DELETE FROM app_user WHERE id_user = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
