package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.Client;

public class ClientRowMapper {
    public Client mapRow(ResultSet resultSet) throws SQLException {
        Client cliente = new Client();
        cliente.setId(resultSet.getInt("id_user"));
        cliente.setName(resultSet.getString("person_name"));
        cliente.setLastName(resultSet.getString("first_name"));
        cliente.setSecondLastName(resultSet.getString("last_name"));
        cliente.setUserName(resultSet.getString("username"));
        cliente.setEmail(resultSet.getString("email"));
        cliente.setPassword(resultSet.getString("password"));
        cliente.setCountry(resultSet.getString("country"));
        cliente.setProfilePicture(resultSet.getString("profile_picture"));
        cliente.setBirthdate(resultSet.getDate("birthdate").toLocalDate());
        return cliente;
    };
}
