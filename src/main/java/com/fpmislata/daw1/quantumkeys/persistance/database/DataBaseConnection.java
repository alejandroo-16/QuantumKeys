package com.fpmislata.daw1.quantumkeys.persistance.database;

public class DataBaseConnection {
    private static DataBaseConnection instance = null;
    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    public static DataBaseConnection getInstance() {
        if (instance == null) {
            instance = new DataBaseConnection();
        }
        return instance;
    }

    public DataBaseConnection() {
        this.dbUrl = "jdbc:mysql://localhost:3306/bd_quantumkeys";
        this.dbUser = "quantumkeys";
        this.dbPassword = "quantumkeys12345";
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
