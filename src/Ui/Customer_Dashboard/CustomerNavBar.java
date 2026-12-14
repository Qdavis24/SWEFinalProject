package Ui.Customer_Dashboard;

import javax.swing.*;
import java.awt.event.ActionListener;

public class CustomerNavBar extends JPanel {
    private JButton checkoutScreenButton;
    private JButton returnEquipmentScreenButton;

    private JButton viewTransactionScreenButton;

    public CustomerNavBar(){
        checkoutScreenButton = new JButton("Checkout");
        returnEquipmentScreenButton = new JButton("Return");
        viewTransactionScreenButton = new JButton("Transaction History");
        initUi();
    }

    public void initUi(){
        add(checkoutScreenButton);
        add(returnEquipmentScreenButton);
        add(viewTransactionScreenButton);
    }
    public void addCheckoutScreenButtonActionListener(ActionListener l) {
        checkoutScreenButton.addActionListener(l);
    }

    public void addReturnScreenButtonActionListener(ActionListener l){
        returnEquipmentScreenButton.addActionListener(l);
    }

    public void addViewTransactionsScreenButtonActionListener(ActionListener l){
        viewTransactionScreenButton.addActionListener(l);
    }
}
