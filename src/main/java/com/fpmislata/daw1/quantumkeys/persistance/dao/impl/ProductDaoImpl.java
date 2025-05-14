package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ProductDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.ProductRowMapper;

public class ProductDaoImpl implements ProductDao {
    private final Connection dataBaseConnection;
    private ProductRowMapper productRowMapper;

    public ProductDaoImpl() {
        this.productRowMapper = new ProductRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance().getConnection();
    }

    @Override
    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM product";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query);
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
        String query = "SELECT * FROM product WHERE id_product = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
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
    public List<Product> findByGenre(String name) {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM product p JOIN product_genre t ON p.id_product = t.id_product JOIN genre g ON t.id_genre = g.id_genre WHERE LOWER(g.genre_name) = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(productRowMapper.mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    @Override
    public List<Product> findByPlatform(String name) {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM product pr JOIN product_platform pp ON pr.id_product = pp.id_product JOIN platform pl ON pp.id_platform = pl.id_platform WHERE LOWER(pl.platform_name) = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(productRowMapper.mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    @Override
    public List<Product> findBySearch(String search) {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM product WHERE LOWER(name_product) LIKE LOWER(?)";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, "%"+search+"%");
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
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
