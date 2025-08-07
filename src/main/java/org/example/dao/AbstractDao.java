package org.example.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

/**
 * Defines configuration for the Database connections
 */
public abstract class AbstractDao {

    private static String URL;
    private static String USER;
    private static String PASSWORD;

    static {
        try (InputStream input = AbstractDao.class.getClassLoader().getResourceAsStream("dbconfig.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("dbconfig.properties file not found");
            }
            prop.load(input);
            URL = prop.getProperty("db.url");
            USER = prop.getProperty("db.user");
            PASSWORD = prop.getProperty("db.password");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB properties\nStart the application again");
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            throw new RuntimeException("Connection failed\nStart the application again");
        }
    }
}