package com.fpmislata.daw1.quantumkeys.persistance.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DataBaseConnection {
    private static DataBaseConnection instance = null;
    private String dbUrl;
    private String dbUser;
    private String dbPassword;
    private Connection connection;

    public static DataBaseConnection getInstance() {
        if (instance == null) {
            instance = new DataBaseConnection();
        }
        return instance;
    }

    private DataBaseConnection() {
        Properties properties = new Properties();
        String applicationFileName = "application.properties";

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(applicationFileName)) {
            properties.load(inputStream);
            this.dbUrl = envVariablesReader(properties.getProperty("db.quantumkeys.url"));
            this.dbUser = envVariablesReader(properties.getProperty("db.quantumkeys.user"));
            this.dbPassword = envVariablesReader(properties.getProperty("db.quantumkeys.password"));

            connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer el archivo application.properties: " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    public String envVariablesReader(String value) {
        if (value == null) {
            return null;
        }
        Pattern pattern = Pattern.compile("\\$\\{(\\w+)}");
        Matcher matcher = pattern.matcher(value);
        StringBuffer stringBuffer = new StringBuffer();

        while (matcher.find()) {
            String varName = matcher.group(1);
            String varValue = System.getenv(varName);
            if (varValue == null) {
                throw new RuntimeException("Ha habido un problema al leer la variable: " + varName);
            }
            matcher.appendReplacement(stringBuffer, varValue);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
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