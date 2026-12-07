package EquipmentManagement;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentRowPanel extends JPanel {
    private JLabel equipmentNameTextField;

    private JLabel equipmentCountTextField;

    private JButton deleteButton;

    private JButton editButton;

    private Equipment e;

    public Equipment getEquipment() {
        return e;
    }

    public EquipmentRowPanel(Equipment e) {
        this.e = e;
        equipmentNameTextField = new JLabel();
        equipmentCountTextField = new JLabel();
        deleteButton = new JButton("Delete");
        deleteButton.setActionCommand(Integer.toString(e.getId()));
        editButton = new JButton("Edit");
        editButton.setActionCommand(Integer.toString(e.getId()));
    }

    public void initUi() {
        equipmentNameTextField.setPreferredSize(new Dimension(100, 20));
        equipmentNameTextField.setText(e.getName());
        equipmentCountTextField.setPreferredSize(new Dimension(100, 20));
        equipmentCountTextField.setText(Integer.toString(e.getQuantityAvailable()));
        add(equipmentNameTextField);
        add(equipmentCountTextField);
        add(editButton);
        add(deleteButton);
    }

    public void addEditButtonActionListener(ActionListener l) {
        editButton.addActionListener(l);
    }

    public void addDeleteButtonActionListener(ActionListener l) {
        deleteButton.addActionListener(l);
    }


}
