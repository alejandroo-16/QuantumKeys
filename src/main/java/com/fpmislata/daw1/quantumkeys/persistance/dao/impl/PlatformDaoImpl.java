package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.persistance.dao.PlatformDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.PlatformRowMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlatformDaoImpl implements PlatformDao {

    private final DataBaseConnection dataBaseConnection;

    private PlatformRowMapper platformRowMapper;

    public PlatformDaoImpl() {
        this.platformRowMapper = new PlatformRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance();
    }

    @Override
    public Platform findById(int id) { // La idea es que este sirva para que te salgan todas las plataformas ordenadas por id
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

    @Override
    public List<Platform> findByIdProduct(int id) {
        List<Platform> platforms = new ArrayList<>();
        String query = "SELECT * FROM platform pl JOIN product_platform pp ON pl.id_platform = pp.id_platform WHERE pp.id_product = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    platforms.add(platformRowMapper.mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return platforms;
    }

    @Override
    public List<Platform> findAllPlatforms() {
        List<Platform> platforms = new ArrayList<>();
        String query = "SELECT * FROM platform";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                platforms.add(platformRowMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return platforms;
    }

    @Override
    public Platform findByPlatform(String name) {
        Platform platform = null;
        String query = "SELECT * FROM platform pl WHERE LOWER(pl.platform_name) = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    platform = platformRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return platform;
    }
}
