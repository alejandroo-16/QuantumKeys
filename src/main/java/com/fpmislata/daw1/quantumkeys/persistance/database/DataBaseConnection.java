package com.fpmislata.daw1.quantumkeys.persistance.database;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DataBaseConnection {
    private static DataBaseConnection instance = null;
    private String dbUrl;
    private String dbUser;
    private String dbPassword;
    private Connection connection;

    public static DataBaseConnection getInstance(String appName) {
        if (instance == null) {
            instance = new DataBaseConnection(appName);
        }
        return instance;
    }

    private DataBaseConnection(String appName) {
        Properties properties = new Properties();
        String applicationFileName = "application.properties";

        if ("test".equals(appName.toLowerCase())) {
            applicationFileName = "application-test.properties";
        }

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(applicationFileName)) {
            properties.load(inputStream);
            this.dbUrl = properties.getProperty("db.quantumkeys.url");
            this.dbUser = properties.getProperty("db.quantumkeys.user");
            this.dbPassword = properties.getProperty("db.quantumkeys.password");

            connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Archivo no encontrado" + e.getMessage());
        }
    }

    static public void execute(Connection connection, String sql) {
        try {
            InputStream inputStream = DataBaseConnection.class.getClassLoader().getResourceAsStream(sql);

            String sqlContext = new String(inputStream.readAllBytes());
            Statement statement = connection.createStatement();
            statement.execute(sqlContext);
        } catch (SQLException | IOException e) {
            e.printStackTrace();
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

    public Connection getConnection() {
        return connection;
    }
}
