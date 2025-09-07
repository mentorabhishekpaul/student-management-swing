package com.creativedevelopers.sms;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
    private static String url;
    private static String user;
    private static String password;

    static {
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            Properties props = new Properties();
            if (in != null) {
                props.load(in);
            }
            url = "jdbc:mysql://localhost/DB_sms"; //props.getProperty("db.url", "jdbc:mysql://localhost:3306/sms_db");
            user = "root"; //props.getProperty("db.user", "root");
            password = ""; //props.getProperty("db.password", "");

            // Optional: explicitly load driver (not required for recent JDBC)
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException ignored) { }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB configuration", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
