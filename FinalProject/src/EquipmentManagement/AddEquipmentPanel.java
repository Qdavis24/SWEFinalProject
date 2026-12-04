package EquipmentManagement;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.event.ActionListener;

public class AddEquipmentPanel extends JPanel {
    private JTextField equipmentNameTextField;
    private JTextField equipmentCountTextField;

    private JButton submitButton;

    public AddEquipmentPanel(){
        equipmentNameTextField = new JTextField("Enter Name of Equipment");
        equipmentCountTextField = new JTextField("Enter Equipment Quantity");
        submitButton = new JButton("Submit equipment");
        initUi();
    }

    public void initUi(){
        add(equipmentNameTextField);
        add(equipmentCountTextField);
        add(submitButton);
    }

    public void addSubmitButtonActionListener(ActionListener l){
        submitButton.addActionListener(l);
    }

    public Equipment getEquipment(){
        return new Equipment(equipmentNameTextField.getText(), Integer.parseInt(equipmentCountTextField.getText()));
    }

}
