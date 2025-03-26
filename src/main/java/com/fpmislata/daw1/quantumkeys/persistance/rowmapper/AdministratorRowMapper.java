package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;

public class AdministratorRowMapper {
    public Administrator mapRow(ResultSet resultSet) throws SQLException {
        Administrator administrator = new Administrator();
        administrator.setId(resultSet.getInt("id_user"));
        administrator.setName(resultSet.getString("person_name"));
        administrator.setLastName(resultSet.getString("first_name"));
        administrator.setSecondLastName(resultSet.getString("last_name"));
        administrator.setUserName(resultSet.getString("username"));
        administrator.setEmail(resultSet.getString("email"));
        administrator.setPassword(resultSet.getString("password"));
        administrator.setCountry(resultSet.getString("country"));
        administrator.setProfilePicture(resultSet.getString("profile_picture"));
        administrator.setBirthdate(resultSet.getDate("birthdate").toLocalDate());
        //administrator.setProducts(resultSet.get("id_product"));
        return administrator;
    };

}
