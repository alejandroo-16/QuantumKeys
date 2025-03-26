package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ProductDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.ProductRowMapper;

public class ProductDaoImpl implements ProductDao {
    private final DataBaseConnection dataBaseConnection;
    private ProductRowMapper productRowMapper;

    public ProductDaoImpl() {
        this.productRowMapper = new ProductRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance();
    }

    @Override
    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM producto";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                products.add(productRowMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    @Override
    public Product findById(int id) {
        Product product = null;
        String query = "SELECT * FROM producto WHERE id_product = ?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    product = productRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return product;
    }

    @Override
    public List<Product> findByGenre(int id) {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM Producto p JOIN tiene t ON p.id_product = t.id_product JOIN genero g ON t.id_genre = g.?";

        try (Connection connection = DriverManager.getConnection(dataBaseConnection.getDbUrl(),
                dataBaseConnection.getDbUser(), dataBaseConnection.getDbPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery(query)) {
                while (resultSet.next()) {
                    products.add(productRowMapper.mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }
}
