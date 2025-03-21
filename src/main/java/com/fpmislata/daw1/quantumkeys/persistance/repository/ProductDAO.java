package com.fpmislata.daw1.quantumkeys.persistance.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public class ProductDAO {
    private final DataSource dataSource;

    public ProductDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM producto";

        try (Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id_product"));
                product.setName(resultSet.getString("name_product"));
                product.setGameDeveloper(resultSet.getString("game_developer"));
                product.setGameDistributor(resultSet.getString("game_distributor"));
                product.setPictureGame(resultSet.getString("picture_game"));
                product.setPictureDeveloper(resultSet.getString("picture_developer"));
                product.setGameDescription(resultSet.getString("game_description"));
                product.setPlatformName(resultSet.getString("platform_name"));
                product.setMinimunRequirements(resultSet.getString("minumum_requirements"));
                product.setRecommendedRequirements(resultSet.getString("recommended_requirements"));
                product.setOriginalPrice(resultSet.getDouble("original_price"));
                product.setDiscountedPrice(resultSet.getDouble("discounted_price"));
                product.setReleaseDate(resultSet.getDate("release_date").toLocalDate());

                products.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public Product findById(int id) {
        Product product = null;
        String query = "SELECT * FROM producto WHERE id_product = ?";

        try (Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    product = new Product();
                    product.setId(resultSet.getInt("id_product"));
                    product.setName(resultSet.getString("name_product"));
                    product.setGameDeveloper(resultSet.getString("game_developer"));
                    product.setGameDistributor(resultSet.getString("game_distributor"));
                    product.setPictureGame(resultSet.getString("picture_game"));
                    product.setPictureDeveloper(resultSet.getString("picture_developer"));
                    product.setGameDescription(resultSet.getString("game_description"));
                    product.setPlatformName(resultSet.getString("platform_name"));
                    product.setMinimunRequirements(resultSet.getString("minumum_requirements"));
                    product.setRecommendedRequirements(resultSet.getString("recommended_requirements"));
                    product.setOriginalPrice(resultSet.getDouble("original_price"));
                    product.setDiscountedPrice(resultSet.getDouble("discounted_price"));
                    product.setReleaseDate(resultSet.getDate("release_date").toLocalDate());

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return product;
    }
}
