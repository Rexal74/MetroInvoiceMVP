package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLException;
import java.sql.SQLOutput;

public class DatabaseConnection {

    private static String URL = "jdbc:postgresql://localhost:5432/metro_invoice_db";
    //private static String URL = "jdbc:postgresql://192.168.1.8:5432/metro_invoice_db";
    private static String USER = "postgres";
    private static String PASSWORD = "Fear4you";

    private static Connection connection = null;

    private DatabaseConnection() {}

    public static Connection getConnection() {
        try{

            if(connection == null || connection.isClosed()){
                connection  = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Successfully connected to postgreSQL");
            }
        }catch(SQLException e){
            System.err.println("Database connection failed");
            e.printStackTrace();;
        }

        return connection;
    }

}
