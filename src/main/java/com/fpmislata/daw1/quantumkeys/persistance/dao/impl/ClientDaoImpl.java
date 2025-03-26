package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ClientDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.ClientRowMapper;


public class ClientDaoImpl implements ClientDao {
    private final DataBaseConnection dataBaseConnection;
    private ClientRowMapper clientRowMapper;

    public ClientDaoImpl() {
        this.dataBaseConnection = DataBaseConnection.getInstance();
        this.clientRowMapper = new ClientRowMapper();
    }

    @Override
    public List<Client> findAllClients() {
        List<Client> clients= new ArrayList<>();
        String query = "SELECT * FROM cliente";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                clients.add(clientRowMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }

    @Override
    public Client findClientById(int id) {
        Client client = null;
        String query = "SELECT * FROM cliente c JOIN usuario u ON u.id_user=c.id_user WHERE c.id_user = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    client = clientRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return client;
    }

    

}
