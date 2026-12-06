package EquipmentManagement.SubPanels;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AddEquipmentPanel extends JPanel {
    private JLabel equipmentNameLabel;

    private JLabel equipmentCountLabel;
    private JTextField equipmentNameTextField;
    private JSpinner equipmentCountSpinner;

    private JButton submitButton;

    public AddEquipmentPanel(){
        equipmentCountLabel = new JLabel("Quantity:");
        equipmentNameLabel = new JLabel("Name:");
        equipmentNameTextField = new JTextField(20);
        equipmentCountSpinner = new JSpinner(new SpinnerNumberModel(0,0, Integer.MAX_VALUE, 1));
        submitButton = new JButton("Submit equipment");
        initUi();
    }

    public void initUi(){
        add(equipmentNameLabel);
        add(equipmentNameTextField);
        add(equipmentCountLabel);
        equipmentCountSpinner.setPreferredSize(new Dimension(60, 20));
        add(equipmentCountSpinner);
        add(submitButton);
    }
    // modify ui methods
    public void setEquipmentName(String name){
        equipmentNameTextField.setText(name);
    }

    public void setEquipmentCount(int count){
        equipmentCountSpinner.setValue(count);
    }

    // action listener assignments
    public void addSubmitButtonActionListener(ActionListener l){
        submitButton.addActionListener(l);
    }

    // extract data methods

    public String getEquipmentName(){
        return equipmentNameTextField.getText();
    }

    public int getEquipmentCount(){
        return (int) equipmentCountSpinner.getValue();
    }

}
