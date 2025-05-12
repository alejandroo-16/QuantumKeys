package com.fpmislata.daw1.quantumkeys.persistance.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.persistance.dao.GenreDao;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.rowmapper.GenreRowMapper;

public class GenreDaoImpl implements GenreDao {

    private final Connection dataBaseConnection;
    private final GenreRowMapper genreRowMapper;

    public GenreDaoImpl() {
        this.genreRowMapper = new GenreRowMapper();
        this.dataBaseConnection = DataBaseConnection.getInstance("normal").getConnection();
    }

    @Override
    public Genre findById(int id) {
        Genre genre = null;
        String query = "SELECT * FROM genre WHERE id_genre = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    genre = genreRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return genre;
    }

    @Override
    public List<Genre> findAll() {
        List<Genre> genres = new ArrayList<>();
        String query = "SELECT * FROM genre";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery();) {
            while (resultSet.next()) {
                genres.add(genreRowMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return genres;
    }

    @Override
    public List<Genre> findByProduct(int id) {
        List<Genre> genres = new ArrayList<>();
        String query = "SELECT * FROM genre g JOIN product_genre t ON g.id_genre = t.id_genre WHERE t.id_product = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    genres.add(genreRowMapper.mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return genres;
    }

    @Override
    public Genre findByGenre(String name) {
        Genre genre = null;
        String query = "SELECT * FROM genre ge WHERE LOWER(ge.genre_name) = ?";

        try (PreparedStatement preparedStatement = dataBaseConnection.prepareStatement(query)) {
            preparedStatement.setString(1, name.toLowerCase());
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    genre = genreRowMapper.mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return genre;
    }
}
