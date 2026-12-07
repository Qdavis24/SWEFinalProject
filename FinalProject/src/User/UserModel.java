package User;

import Database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;

public class UserModel {
    private static Connection connection;

    public static ArrayList<User> allUsers = new ArrayList<>();

    public UserModel() {
        try {
            connection = DatabaseConnection.getConnection();
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS User (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "role TEXT NOT NULL)";
        try {
            Statement statement = connection.createStatement();
            statement.execute(cmd);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create User table.", e);
        }
    }

    public static void addUser(User u) {
        String query = "INSERT INTO User(name, role) VALUES (?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, u.getName());
            statement.setString(2, u.getRole().name());
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to add user " + u.getName() + ".", ex);
        }
    }

    public static ArrayList<User> getAllUsers() {
        ArrayList<User> newUsers = new ArrayList<>();
        String query = "SELECT id, name, role FROM User ORDER BY name";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                User u = new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        User.Role.valueOf(rs.getString("role")));
                newUsers.add(u);
            }
            allUsers = newUsers;
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load users.", ex);
        }
        return allUsers;
    }
}
