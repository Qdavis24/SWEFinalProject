package Equipment;

import java.sql.*;
import java.util.ArrayList;

import Database.DatabaseConnection;

import javax.swing.plaf.nimbus.State;


public class EquipmentModel {
    private static Connection connection;
    public static ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();

    public EquipmentModel(){
        try {
            connection = DatabaseConnection.getConnection();
            createTableIfNotExists();
            getAllEquipment();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS Equipment (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "name TEXT UNIQUE NOT NULL," +
                     "quantityAvailable INT NOT NULL" +
                     ")";
        Statement statement;
        try {
            statement = connection.createStatement();
            statement.execute(cmd);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void addEquipment(Equipment e){ // try with resources? ask mal about that for closing statements
        String query = "INSERT INTO Equipment(name, quantityAvailable) VALUES (?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, e.getName());
            statement.setInt(2, e.getQuantityAvailable());
            statement.executeUpdate();
            allEquipment = getAllEquipment();
        } catch (SQLException ex) {
            throw new RuntimeException("Equipment name: " + e.getName() + " is already taken.");
        }
    }

    public static void updateEquipment(Equipment e){
        String query = "UPDATE Equipment SET name = ?, quantityAvailable=? WHERE id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, e.getName());
            statement.setInt(2, e.getQuantityAvailable());
            statement.setInt(3, e.getId());
            statement.executeUpdate();
            allEquipment = getAllEquipment();
        } catch (SQLException ex){
            throw new RuntimeException(ex);
        }
    }

    public static void deleteEquipment(Equipment e){
        String query = "DELETE FROM Equipment WHERE id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, e.getId());
            statement.executeUpdate();
            allEquipment = getAllEquipment();
        } catch (SQLException ex){
            throw new RuntimeException(ex);
        }
    }

    public static ArrayList<Equipment> getAllEquipment(){
        ArrayList<Equipment> newEquipmentList = new ArrayList<>();
        String query = "SELECT * FROM Equipment";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while(rs.next()){
                Equipment newEquipment = new Equipment(rs.getInt(1), rs.getString(2), rs.getInt(3));
                newEquipmentList.add(newEquipment);
            }
            allEquipment = newEquipmentList;
        } catch (SQLException ex){
            throw new RuntimeException(ex);
        }
        return allEquipment;
    }

    public static ArrayList<Equipment> getAllAvailableEquipment(){
        ArrayList<Equipment> availableEquipment = new ArrayList<>();
        String query = "SELECT * FROM Equipment WHERE quantityAvailable > 0";
        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()){
                Equipment equipment = new Equipment(rs.getInt("id"), rs.getString("name"), rs.getInt("quantityAvailable"));
                availableEquipment.add(equipment);
            }
        } catch(SQLException ex){
            throw new RuntimeException(ex);
        }
        return availableEquipment;
    }
}
