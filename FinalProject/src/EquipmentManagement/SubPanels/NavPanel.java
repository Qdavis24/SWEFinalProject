package EquipmentManagement.SubPanels;

import javax.swing.*;
import java.awt.event.ActionListener;

public class NavPanel extends JPanel {
    private JButton addEquipmentButton;
    private JButton viewTransactionsButton;
    private JButton viewEquipmentButton;

    public NavPanel() {
        addEquipmentButton = new JButton("Add Equipment");
        viewEquipmentButton = new JButton("View Equipment");
        viewTransactionsButton = new JButton("View Transactions");
        initUi();
    }

    public void initUi() {
        add(addEquipmentButton);
        add(viewEquipmentButton);
        add(viewTransactionsButton);
    }

    // action listener assignments
    public void addAddEquipmentButtonActionListener(ActionListener l) {
        addEquipmentButton.addActionListener(l);
    }

    public void addViewEquipmentButtonActionListener(ActionListener l) {
        viewEquipmentButton.addActionListener(l);
    }

    public void addViewTransactionsButtonActionListener(ActionListener l) {
        viewTransactionsButton.addActionListener(l);
    }
}
