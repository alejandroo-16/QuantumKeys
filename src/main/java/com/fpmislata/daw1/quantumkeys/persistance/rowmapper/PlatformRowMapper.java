package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlatformRowMapper {

    public Platform mapRow(ResultSet resultSet) throws SQLException {
        Platform platform = new Platform();
        platform.setId(resultSet.getInt("id_platform"));
        platform.setName(resultSet.getString("platform_name"));
        platform.setPlatformPicture(resultSet.getString("platform_picture"));
        return platform;
    }
}
