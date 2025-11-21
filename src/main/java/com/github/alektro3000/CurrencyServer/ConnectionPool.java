package com.github.alektro3000.CurrencyServer;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.postgresql.Driver;

public class ConnectionPool {
    static {
        loadDriver();
    }
    private static void loadDriver() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                PropertiesUtil.getProperty("db.url"),
                PropertiesUtil.getProperty("db.user"),
                PropertiesUtil.getProperty("db.password"));
    }
}
