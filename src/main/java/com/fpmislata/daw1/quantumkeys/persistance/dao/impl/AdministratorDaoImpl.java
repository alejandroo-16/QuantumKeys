package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;
import com.fpmislata.daw1.quantumkeys.persistance.dao.AdministratorDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.AdministratorRowMapper;

public class AdministratorDaoImpl implements AdministratorDao {
    private final DataBaseConnection dataBaseConnection;
    private AdministratorRowMapper administratorRowMapper;

    public AdministratorDaoImpl() {
        this.administratorRowMapper = new AdministratorRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance();
    }

    @Override
    public Administrator findAdminById(int id) {
        Administrator administrator = null;
        String query = "SELECT * FROM administrador a JOIN usuario u ON u.id_user=a.id_user WHERE a.id_user = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    administrator = administratorRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return administrator;
    }

    @Override
    public List<Administrator> findAllAdmins() {
        List<Administrator> administrators= new ArrayList<>();
        String query = "SELECT * FROM administrador";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                administrators.add(administratorRowMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return administrators;
    }

    
}
