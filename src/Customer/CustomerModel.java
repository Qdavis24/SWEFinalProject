package Customer;

import Database.DatabaseConnection;
import Equipment.Equipment;
import Transaction.Transaction;
import User.User;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CustomerModel {
    private static Connection connection;

    public static ArrayList<Customer> allCustomers = new ArrayList<>();

    public CustomerModel() {
        try {
            connection = DatabaseConnection.getConnection();
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS Customer (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "userId INTEGER NOT NULL,  " +
                "FOREIGN KEY (userId) REFERENCES User(id)" +
                ");";
        Statement statement;
        try {
            statement = connection.createStatement();
            statement.execute(cmd);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int addCustomer(Customer c) {
        String query = "INSERT INTO Customer(userId) " +
                "VALUES (?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, c.getUser().getId());
            statement.executeUpdate();
            ResultSet keys = statement.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to add customer.", ex);
        }
        return -1;
    }

    public static ArrayList<Customer> getAllCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();
        String query = "SELECT c.id AS customerId, u.id AS userId, u.userName AS username, u.password AS password, u.role AS role FROM Customer c " +
                "JOIN User u ON c.userId = u.id;";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                User user = new User(rs.getInt("userId"), rs.getString("username"), rs.getString("password"), User.Role.valueOf(rs.getString("role")));
                Customer customer = new Customer(rs.getInt("customerId"), user);
                customers.add(customer);
            }
            allCustomers = customers;
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load customers.", ex);
        }
        return allCustomers;
    }

    public static Customer getCustomerByUser(User u) {
        String query = "SELECT id FROM Customer WHERE userId = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, u.getId());
            ResultSet rs = statement.executeQuery();
            if (!rs.next()) {
                return null;
            }
            return new Customer(rs.getInt("id"), u);
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load customer.", ex);
        }
    }


}
