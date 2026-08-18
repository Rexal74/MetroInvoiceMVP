package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLException;
import java.sql.SQLOutput;

public class DatabaseConnection {


    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        // Return a brand new, completely separate tunnel every single time this is called
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/metro_invoice_db",
                "postgres",
                "Fear4you" // Change to your actual password
        );
    }

}
