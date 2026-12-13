package Ui.Customer_Dashboard.CheckoutEquipmentScreen;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CheckoutEquipmentListItem extends JPanel {
    private Equipment e;
    private JLabel nameLabel;
    private JLabel quantityLabel;
    private JButton checkoutButton;

    public CheckoutEquipmentListItem(Equipment e){
        this.e = e;
        nameLabel = new JLabel("Name: " + e.getName());
        quantityLabel = new JLabel("Count: " + e.getQuantityAvailable());
        checkoutButton = new JButton("Checkout");

        initUi();
    }

    public void initUi(){
        nameLabel.setPreferredSize(new Dimension(100, 50));
        quantityLabel.setPreferredSize(new Dimension(50, 50));

        add(nameLabel);
        add(quantityLabel);
        add(checkoutButton);
    }

    public Equipment getE() {
        return e;
    }

    public void setCheckoutButtonActionListener(ActionListener l){
        checkoutButton.addActionListener(l);
    }
}
