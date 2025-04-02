package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDAO;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.PlatformRowMapper;

import java.sql.*;

public class PlatformDAOImpl implements PlatformDAO {

    private final DataBaseConnection dataBaseConnection;

    private PlatformRowMapper platformRowMapper;

    public PlatformDAOImpl() {
        this.platformRowMapper = new PlatformRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance();
    }

    @Override
    public Platform findById(int id) {
        Platform platform = new Platform();
        String query = "SELECT * FROM platform WHERE p.id_product = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                platformRowMapper.mapRow(resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return platform;
    }
}
