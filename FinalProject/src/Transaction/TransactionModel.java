package Transaction;

import Database.DatabaseConnection;
import Equipment.Equipment;
import User.User;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransactionModel {
    private static Connection connection;

    public static ArrayList<Transaction> allTransactions = new ArrayList<>();

    public TransactionModel() {
        try {
            connection = DatabaseConnection.getConnection();
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS Transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "userId INTEGER NOT NULL, " +
                "equipmentId INTEGER NOT NULL, " +
                "checkoutDate TEXT NOT NULL, " +
                "expectedReturnDate TEXT NOT NULL, " +
                "returnDate TEXT, " +
                "FOREIGN KEY (userId) REFERENCES User(id), " +
                "FOREIGN KEY (equipmentId) REFERENCES Equipment(id))";
        Statement statement;
        try {
            statement = connection.createStatement();
            statement.execute(cmd);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void addTransaction(Transaction t) {
        String query = "INSERT INTO Transactions(userId, equipmentId, checkoutDate, expectedReturnDate) " +
                "VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, t.getBorrower().getId());
            statement.setInt(2, t.getEquipment().getId());
            statement.setString(3, t.getCheckoutDate().toString());
            statement.setString(4, t.getExpectedReturnDate().toString());
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to add transaction.", ex);
        }
    }

    public static void markReturned(Transaction t) {
        String query = "UPDATE Transactions SET returnDate = ? WHERE id = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, t.getReturnDate().toString());
            statement.setInt(2, t.getId());
            int rowsUpdated = statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to mark transaction " + t.getId() + " as returned.", ex);
        }


    }

    public static ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> newTransactions = new ArrayList<>();
        String query = "SELECT t.id, t.checkoutDate, t.expectedReturnDate, t.returnDate, " +
                "u.id AS userId, u.name AS userName, u.role AS userRole, " +
                "e.id AS equipmentId, e.name AS equipmentName, e.quantityAvailable " +
                "FROM Transactions t " +
                "JOIN User u ON t.userId = u.id " +
                "JOIN Equipment e ON t.equipmentId = e.id " +
                "ORDER BY t.checkoutDate DESC";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                User borrower = new User(rs.getInt("userId"), rs.getString("userName"), User.Role.valueOf(rs.getString("userRole")));
                Equipment equipment = new Equipment(
                        rs.getInt("equipmentId"),
                        rs.getString("equipmentName"),
                        rs.getInt("quantityAvailable"));

                String returnText = rs.getString("returnDate");
                LocalDate returnDate = (returnText == null) ? null : LocalDate.parse(returnText);

                Transaction t = new Transaction(
                        rs.getInt("id"),
                        borrower,
                        equipment,
                        LocalDate.parse(rs.getString("checkoutDate")),
                        LocalDate.parse(rs.getString("expectedReturnDate")),
                        returnDate);

                newTransactions.add(t);
            }
            allTransactions = newTransactions;
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load transactions.", ex);
        }
        return allTransactions;
    }

}
