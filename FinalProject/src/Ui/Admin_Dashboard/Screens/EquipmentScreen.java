package Ui.Admin_Dashboard.Screens;

import Ui.Admin_Dashboard.Screens.EquipmentScreenComponents.EquipmentForm;
import Ui.Admin_Dashboard.Screens.EquipmentScreenComponents.EquipmentList;
import Equipment.Equipment;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class EquipmentScreen extends JPanel {
    public EquipmentForm equipmentForm;
    public EquipmentList equipmentList;

    public EquipmentScreen(){
        equipmentForm = new EquipmentForm();
        equipmentList = new EquipmentList();
        initUi();
    }

    public void initUi(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(equipmentForm);
        add(equipmentList);
    }

    public void provideEquipmentCollection(ArrayList<Equipment> equipment){
        equipmentList.provideEquipment(equipment);
    }

    public void addSubmitButtonActionListener(ActionListener l){
        equipmentForm.addSubmitButtonActionListener(l);
    }

    public void addDeleteButtonActionListener(ActionListener l){
        equipmentList.addDeleteButtonActionListener(l);
    }

    public void addEditButtonActionListener(ActionListener l){
        equipmentList.addEditButtonActionListener(l);
    }


}
