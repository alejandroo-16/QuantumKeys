package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

public class UserRowMapper {
    public User mapRow(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setId(resultSet.getInt("id_user"));
        user.setName(resultSet.getString("person_name"));
        user.setLastName(resultSet.getString("first_name"));
        user.setSecondLastName(resultSet.getString("last_name"));
        user.setUserName(resultSet.getString("username"));
        user.setEmail(resultSet.getString("email"));
        user.setPassword(resultSet.getString("user_password"));
        user.setCountry(resultSet.getString("country"));
        user.setProfilePicture(resultSet.getString("profile_picture"));
        user.setBirthdate(resultSet.getDate("birthdate").toLocalDate());
        return user;
    }
}
