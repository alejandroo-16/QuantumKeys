package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;

public class ProductRowMapper {
    private final GenreDao genreDao;

    public ProductRowMapper() {
        this.genreDao = new GenreDaoImpl();
    }

    public Product mapRow(ResultSet resultSet) throws SQLException {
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
        product.setGenres(genreDao.findByProduct(product.getId()));
        return product;
    }

}
