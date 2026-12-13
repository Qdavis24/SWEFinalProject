package Ui.Admin_Dashboard.Screens.EquipmentScreenComponents;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentListItem extends JPanel {
    private JLabel equipmentNameTextField;

    private JLabel equipmentCountTextField;

    private JButton deleteButton;

    private JButton editButton;

    private Equipment e;

    public Equipment getEquipment() {
        return e;
    }

    public EquipmentListItem(Equipment e) {
        this.e = e;
        equipmentNameTextField = new JLabel();
        equipmentCountTextField = new JLabel();
        deleteButton = new JButton("Delete");
        deleteButton.setActionCommand(Integer.toString(e.getId()));
        editButton = new JButton("Edit");
        editButton.setActionCommand(Integer.toString(e.getId()));
    }

    public void initUi() {
        setMaximumSize(new Dimension(400, 50));

        equipmentNameTextField.setPreferredSize(new Dimension(100, 50));
        equipmentCountTextField.setPreferredSize(new Dimension(100, 50));

        equipmentNameTextField.setText(e.getName());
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
