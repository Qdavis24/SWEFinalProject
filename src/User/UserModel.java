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
                     "username TEXT UNIQUE NOT NULL, " +
                     "password TEXT NOT NULL," +
                     "role TEXT NOT NULL" +
                     ")";
        try {
            Statement statement = connection.createStatement();
            statement.execute(cmd);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create User table.", e);
        }
    }

    public static int addUser(User u) {
        String query = "INSERT INTO User(username, password, role) VALUES (?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, u.getUsername());
            statement.setString(2, u.getHashedPassword());
            statement.setString(3, u.getRole().name());
            statement.executeUpdate();
            ResultSet keys = statement.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        } catch (SQLException ex) {
            throw new RuntimeException("Username: " + u.getUsername() + " is already taken.", ex);
        }
        return -1;
    }

    public static ArrayList<User> getAllUsers() {
        ArrayList<User> newUsers = new ArrayList<>();
        String query = "SELECT id, username, password, role FROM User";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                User u = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        User.Role.valueOf(rs.getString("role")));
                newUsers.add(u);
            }
            allUsers = newUsers;
        } catch (SQLException ex) {
            throw new RuntimeException("Failed to load users.", ex);
        }
        return allUsers;
    }

    public static User getUserByUsername(String username) {
        String query = "SELECT * FROM USER WHERE username = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            ResultSet rs = statement.executeQuery();
            if (!rs.next()) return null;
            return new User(rs.getInt("id"), rs.getString("username"),
                    rs.getString("password"), User.Role.valueOf(rs.getString("role")));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
