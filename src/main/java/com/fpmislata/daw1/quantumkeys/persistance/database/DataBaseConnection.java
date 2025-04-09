package com.fpmislata.daw1.quantumkeys.persistance.database;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DataBaseConnection {
    private static DataBaseConnection instance = null;
    private String dbUrl;
    private String dbUser;
    private String dbPassword;

    public static DataBaseConnection getInstance() {
        if (instance == null) {
            instance = new DataBaseConnection();
        }
        return instance;
    }

    private DataBaseConnection() {
        Properties properties = new Properties();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(inputStream);
            this.dbUrl = properties.getProperty("db.quantumkeys.url");
            this.dbUser = properties.getProperty("db.quantumkeys.user");
            this.dbPassword = properties.getProperty("db.quantumkeys.password");
        } catch (IOException e) {
            throw new RuntimeException("Archivo no encontrado" + e.getMessage());
        }
    }

    public String getDbUrl() {
        return dbUrl;
    }

    public String getDbUser() {
        return dbUser;
    }

    public String getDbPassword() {
        return dbPassword;
    }

}
