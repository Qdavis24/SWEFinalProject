package Transaction;

import Customer.Customer;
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
                "customerId INTEGER NOT NULL, " +
                "equipmentId INTEGER NOT NULL, " +
                "checkoutDate TEXT NOT NULL, " +
                "expectedReturnDate TEXT NOT NULL, " +
                "returnDate TEXT, " +
                "FOREIGN KEY (customerId) REFERENCES Customer(id), " +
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
        String query = "INSERT INTO Transactions(customerId, equipmentId, checkoutDate, expectedReturnDate) " +
                "VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, t.getCustomer().getUser().getId());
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
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to mark transaction " + t.getId() + " as returned.", ex);
        }


    }

    public static ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> newTransactions = new ArrayList<>();
        String query =
                "SELECT t.id AS transactionId, t.checkoutDate, t.expectedReturnDate, t.returnDate, " +
                        "e.id AS equipmentId, e.name AS equipmentName, e.quantityAvailable AS equipmentCount, " +
                        "c.userId AS customerId, " +
                        "u.id AS userId, u.username, u.role " +
                        "FROM Transactions t " +
                        "JOIN Equipment e ON t.equipmentId = e.id " +
                        "JOIN Customer c ON t.customerId = c.userId " +
                        "JOIN User u ON c.userId = u.id " +
                        "ORDER BY t.checkoutDate DESC";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                var equipment = new Equipment(rs.getInt("equipmentId"), rs.getString("equipmentName"), rs.getInt("equipmentCount"));

                var user = new User(rs.getInt("userId"), rs.getString("username"), null, User.Role.valueOf(rs.getString("role")));
                var customer = new Customer(rs.getInt("customerId"), user);

                String returnText = rs.getString("returnDate");
                LocalDate returnDate = (returnText == null) ? null : LocalDate.parse(returnText);

                var transaction = new Transaction(
                        rs.getInt("transactionId"),
                        customer,
                        equipment,
                        LocalDate.parse(rs.getString("checkoutDate")),
                        LocalDate.parse(rs.getString("expectedReturnDate")),
                        returnDate);

                newTransactions.add(transaction);
            }
            allTransactions = newTransactions;
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load transactions.", ex);
        }
        return allTransactions;
    }

    public static ArrayList<Transaction> getUnresolvedTransactionsByCustomer(Customer customer) {
        ArrayList<Transaction> transactions = new ArrayList<>();
        String query =
                "SELECT t.id AS transactionId, t.checkoutDate, t.expectedReturnDate, t.returnDate, " +
                        "e.id AS equipmentId, e.name AS equipmentName, e.quantityAvailable AS equipmentCount " +
                        "FROM Transactions t " +
                        "JOIN Equipment e ON t.equipmentId = e.id " +
                        "WHERE t.customerId = ? AND t.returnDate IS NULL ";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, customer.getId());
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                var equipment = new Equipment(rs.getInt("equipmentId"), rs.getString("equipmentName"), rs.getInt("equipmentCount"));

                String returnText = rs.getString("returnDate");
                LocalDate returnDate = (returnText == null) ? null : LocalDate.parse(returnText);

                var transaction = new Transaction(
                        rs.getInt("transactionId"),
                        customer,
                        equipment,
                        LocalDate.parse(rs.getString("checkoutDate")),
                        LocalDate.parse(rs.getString("expectedReturnDate")),
                        returnDate);

                transactions.add(transaction);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load transactions for customer " + customer.getId() + ".", ex);
        }
        return transactions;
    }

    public static ArrayList<Transaction> getAllTransactionsByCustomer(Customer customer) {
        ArrayList<Transaction> transactions = new ArrayList<>();
        String query =
                "SELECT t.id AS transactionId, t.checkoutDate, t.expectedReturnDate, t.returnDate, " +
                        "e.id AS equipmentId, e.name AS equipmentName, e.quantityAvailable AS equipmentCount " +
                        "FROM Transactions t " +
                        "JOIN Equipment e ON t.equipmentId = e.id " +
                        "WHERE t.customerId = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, customer.getId());
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                var equipment = new Equipment(rs.getInt("equipmentId"), rs.getString("equipmentName"), rs.getInt("equipmentCount"));

                String returnText = rs.getString("returnDate");
                LocalDate returnDate = (returnText == null) ? null : LocalDate.parse(returnText);

                var transaction = new Transaction(
                        rs.getInt("transactionId"),
                        customer,
                        equipment,
                        LocalDate.parse(rs.getString("checkoutDate")),
                        LocalDate.parse(rs.getString("expectedReturnDate")),
                        returnDate);

                transactions.add(transaction);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load transactions for customer " + customer.getId() + ".", ex);
        }
        return transactions;
    }
}
