package Ui.Admin_Dashboard;

import javax.swing.*;
import java.awt.event.ActionListener;

public class AdminNavBar extends JPanel {
    private JButton viewTransactionsButton;
    private JButton viewEquipmentButton;

    public AdminNavBar() {
        viewEquipmentButton = new JButton("View Equipment");
        viewTransactionsButton = new JButton("View Transactions");
        initUi();
    }

    public void initUi() {
        add(viewEquipmentButton);
        add(viewTransactionsButton);
    }

    // action listener assignments
    public void addViewEquipmentButtonActionListener(ActionListener l) {
        viewEquipmentButton.addActionListener(l);
    }

    public void addViewTransactionsButtonActionListener(ActionListener l) {
        viewTransactionsButton.addActionListener(l);
    }
}
