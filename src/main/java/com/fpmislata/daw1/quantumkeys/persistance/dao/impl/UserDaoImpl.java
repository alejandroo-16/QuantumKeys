package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.fpmislata.daw1.quantumkeys.common.utils.PasswordUtil;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.UserRowMapper;

public class UserDaoImpl implements UserDao {
    private final Connection dataBaseConnection;
    private UserRowMapper userRowMapper;

    public UserDaoImpl() {
        this.userRowMapper = new UserRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance().getConnection();
    }

    @Override
    public User findById(int id_user) {
        User user = null;
        String query = "SELECT * FROM app_user WHERE id_user = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id_user);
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
        String query = "INSERT INTO app_user (person_name, first_name, last_name, username, email, user_password, country, profile_picture, birthdate, gender) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getPerson_name());
            preparedStatement.setString(2, user.getFirst_name());
            preparedStatement.setString(3, user.getLast_name());
            preparedStatement.setString(4, user.getUsername());
            preparedStatement.setString(5, user.getEmail());
            preparedStatement.setString(6, user.getUser_password());
            preparedStatement.setString(7, user.getCountry());
            preparedStatement.setString(8, user.getProfile_picture());
            preparedStatement.setDate(9, java.sql.Date.valueOf(user.getBirthdate()));
            preparedStatement.setString(10, user.getGender());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;

    }

    @Override
    public boolean deleteUser(int id) {
        String query = "DELETE FROM app_user WHERE id_user = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false; 
        }
    }

    @Override
    public User verifyCredentials(String username, String user_password) {
        User user = null;
        String query = "SELECT * FROM app_user WHERE username = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, username);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String realPassword = resultSet.getString("user_password");
                    if (PasswordUtil.matches(user_password, realPassword)) {
                        user = userRowMapper.mapRow(resultSet);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;

    }

    @Override
    public void updateUser(User user) {
        String query = "UPDATE app_user SET username=?, email=?, user_password=?,profile_picture=? WHERE id_user=?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getUser_password());
            preparedStatement.setString(4, user.getProfile_picture());
            preparedStatement.setInt(5, user.getId_user());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
