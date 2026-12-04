package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URI = "jdbc:sqlite:EquipmentSystem.db";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) return connection;
        connection = DriverManager.getConnection(URI);
        return connection;
    }

    public static void closeConnection() throws SQLException {
        if (connection == null || connection.isClosed()) return;
        connection.close();
    }
}
