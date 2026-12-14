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
        nameLabel = new JLabel(e.getName());
        quantityLabel = new JLabel(Integer.toString(e.getQuantityAvailable()));
        checkoutButton = new JButton("Checkout");

        initUi();
    }

    public void initUi(){
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        nameLabel.setPreferredSize(new Dimension(100, 50));
        quantityLabel.setPreferredSize(new Dimension(100, 50));
        add(new JLabel("Equipment Name: "));
        add(nameLabel);
        add(new JLabel("Available Quantity: "));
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
