package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.sql.DataSource; // or your existing connection method

public class DatabaseConnection {

    // Holds the active transaction connection for the current thread
    private static final ThreadLocal<Connection> currentConnection = new ThreadLocal<>();

    public static Connection getConnection() throws SQLException {
        // If a transaction has already bound a connection to this thread, use it!
        Connection conn = currentConnection.get();
        if (conn != null && !conn.isClosed()) {
            return conn;
        }

        // Otherwise, open a normal connection from the pool/driver
        return DriverManager.getConnection("jdbc:postgresql://...", "user", "pass");
        // (Use whatever your existing connection logic is here)
    }

    // Called at the start of your transaction (in InvoiceService)
    public static void beginTransaction() throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:postgresql://...", "user", "pass");
        conn.setAutoCommit(false);
        currentConnection.set(conn);
    }

    // Called on commit
    public static void commitTransaction() throws SQLException {
        Connection conn = currentConnection.get();
        if (conn != null) {
            conn.commit();
            conn.setAutoCommit(true);
            conn.close();
            currentConnection.remove(); // Clean up thread-local
        }
    }

    // Called on rollback
    public static void rollbackTransaction() {
        Connection conn = currentConnection.get();
        if (conn != null) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                currentConnection.remove(); // Clean up thread-local
            }
        }
    }
}