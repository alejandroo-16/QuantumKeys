package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

public class UserRowMapper {
    public User mapRow(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setId(resultSet.getInt("id_user"));
        user.setPerson_name(resultSet.getString("person_name"));
        user.setFirst_name(resultSet.getString("first_name"));
        user.setLast_name(resultSet.getString("last_name"));
        user.setUsername(resultSet.getString("username"));
        user.setEmail(resultSet.getString("email"));
        user.setUser_password(resultSet.getString("user_password"));
        user.setCountry(resultSet.getString("country"));
        user.setProfile_picture(resultSet.getString("profile_picture"));
        user.setBirthdate(resultSet.getDate("birthdate").toLocalDate());
        user.setGender(resultSet.getString("gender"));

        return user;
    }
}
