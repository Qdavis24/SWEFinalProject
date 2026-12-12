package Customer_Dashboard.CheckoutEquipmentScreen;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.event.ActionListener;

public class CheckoutEquipmentListItem extends JPanel {
    private Equipment e;
    private JLabel nameLabel;
    private JLabel quantityLabel;
    private JButton checkoutButton;

    public CheckoutEquipmentListItem(Equipment e){
        System.out.println(e);
        this.e = e;
        nameLabel = new JLabel("Name: " + e.getName());
        quantityLabel = new JLabel("Count: " + Integer.toString(e.getQuantityAvailable()));
        checkoutButton = new JButton("Checkout");

        initUi();
    }

    public void initUi(){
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
