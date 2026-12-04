package Transaction;

import Database.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TransactionModel {
    private Connection connection;

    public TransactionModel(){
        try {
            connection = DatabaseConnection.getConnection();
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS Equipment (" +
                "id INT PRIMARY KEY AUTO INCREMENT," +
                "equipmentFK INT NOT NULL," +
                "checkoutDate DATE NOT NULL," +
                "expectedReturnDate DATE NOT NULL," +
                "returnDate DATE)";
        Statement statement;
        try {
            statement = connection.createStatement();
            statement.execute(cmd);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
