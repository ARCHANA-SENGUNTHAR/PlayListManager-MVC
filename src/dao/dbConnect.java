package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbConnect {
    private static final String URL = "jdbc:mysql://localhost:3306/playlist_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Archana@2005";

    public static Connection getConnection() {
        try {
            // IMPORTANT: Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
            e.printStackTrace();
            throw new RuntimeException("Driver Error.");
        } catch (SQLException e) {
            System.out.println("SQL Connection Error!");
            e.printStackTrace();
            throw new RuntimeException("Database Connection Error.");
        }
    }
}
