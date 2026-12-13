package Ui.Admin_Dashboard.Screens.EquipmentScreenComponents;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentForm extends JPanel {

    public enum FormMode {
        EDIT,
        CREATE
    }

    private JLabel equipmentNameLabel;

    private JLabel equipmentCountLabel;
    private JTextField equipmentNameTextField;
    private JSpinner equipmentCountSpinner;
    private JButton submitButton;
    public FormMode mode = FormMode.CREATE;
    private Equipment equipment;

    public EquipmentForm() {
        equipmentCountLabel = new JLabel("Quantity:");
        equipmentNameLabel = new JLabel("Name:");
        equipmentNameTextField = new JTextField(20);
        equipmentCountSpinner = new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));
        submitButton = new JButton("Add");
        initUi();
    }

    public void setEquipment(Equipment e) {
        equipment = e;
        updateFormFields(e);
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void initUi() {
        equipmentNameTextField.setPreferredSize(new Dimension(60, 20));
        equipmentCountSpinner.setPreferredSize(new Dimension(60, 20));

        add(equipmentNameLabel);
        add(equipmentNameTextField);
        add(equipmentCountLabel);
        add(equipmentCountSpinner);
        add(submitButton);
    }

    // modify ui methods
    public void clearForm() {
        equipmentNameTextField.setText("");
        equipmentCountSpinner.setValue(0);
        mode = FormMode.CREATE;
        submitButton.setText("Submit");
    }

    public void updateFormFields(Equipment e) {
        equipmentNameTextField.setText(e.getName());
        equipmentCountSpinner.setValue(e.getQuantityAvailable());
        submitButton.setText("Update");
    }


    // action listener assignments
    public void addSubmitButtonActionListener(ActionListener l) {
        submitButton.addActionListener(l);
    }

    // extract data methods
    public String getEquipmentName() {
        return equipmentNameTextField.getText();
    }

    public int getEquipmentCount() {
        return (int) equipmentCountSpinner.getValue();
    }


}
