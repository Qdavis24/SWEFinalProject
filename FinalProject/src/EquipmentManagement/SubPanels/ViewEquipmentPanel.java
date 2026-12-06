package EquipmentManagement.SubPanels;

import Equipment.Equipment;

import javax.swing.*;
import java.util.ArrayList;

public class ViewEquipmentPanel extends JPanel {
    private JTable equipmentTable;

    private JTextArea tempEquipmentDisplay;

    public ViewEquipmentPanel(){
        equipmentTable = new JTable();
        tempEquipmentDisplay = new JTextArea();
        initUi();
    }

    public void initUi(){
        //add(equipmentTable);
        add(tempEquipmentDisplay);
    }

    public void provideEquipment(ArrayList<Equipment> equipment){
        String output = "";
        for(Equipment e : equipment){
            output += e.toString() + "\n";
        }
        tempEquipmentDisplay.setText(output);
    }
}
