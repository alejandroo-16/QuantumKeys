package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;

public class GenreRowMapper {
    public Genre mapRow(ResultSet resultSet) throws SQLException {
        Genre genre = new Genre();
        genre.setId(resultSet.getInt("id_genre"));
        genre.setName(resultSet.getString("genre_name"));
        return genre;
    }
}
