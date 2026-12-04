package Equipment;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import Database.DatabaseConnection;


public class EquipmentModel {
    private Connection connection;

    public static ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();

    public EquipmentModel(){
        allEquipment.add(new Equipment("Scissors", 10));
        allEquipment.add(new Equipment("Scissors", 10));
        allEquipment.add(new Equipment("Scissors", 10));
        allEquipment.add(new Equipment("Scissors", 10));
//        try {
//            connection = DatabaseConnection.getConnection();
//            createTableIfNotExists();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }

    private void createTableIfNotExists() {
        String cmd = "CREATE TABLE IF NOT EXISTS Equipment (" +
                "id INT PRIMARY KEY AUTO INCREMENT," +
                "name VARCHAR(30) UNIQUE NOT NULL" +
                "quantityAvailable INT NOT NULL,)";
        Statement statement;
        try {
            statement = connection.createStatement();
            statement.execute(cmd);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void addEquipment(Equipment e){
        allEquipment.add(e);
    }
}
