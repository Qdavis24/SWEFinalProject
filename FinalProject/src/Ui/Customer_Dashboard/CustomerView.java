package Ui.Customer_Dashboard;

import Ui.Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentScreen;
import Ui.Customer_Dashboard.ReturnEquipmentScreen.ReturnEquipmentScreen;
import Ui.Customer_Dashboard.TransactionHistoryScreen.ViewTransactionsScreen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerView extends JPanel{
    private NavBar nav;
    private JPanel placeholderPanel;

    public CheckoutEquipmentScreen checkoutEquipmentScreen;

    public ReturnEquipmentScreen returnEquipmentScreen;

    public ViewTransactionsScreen viewTransactionsScreen;

    public CustomerView(){
        nav = new NavBar();
        placeholderPanel = new JPanel(new BorderLayout());
        checkoutEquipmentScreen = new CheckoutEquipmentScreen();
        returnEquipmentScreen = new ReturnEquipmentScreen();
        viewTransactionsScreen = new ViewTransactionsScreen();

        initUi();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        add(nav, BorderLayout.NORTH);
        add(placeholderPanel, BorderLayout.CENTER);
        switchPanel(checkoutEquipmentScreen);
    }

    public void switchPanel(JPanel panel){
        placeholderPanel.removeAll();
        placeholderPanel.add(panel, BorderLayout.CENTER);
        placeholderPanel.revalidate();
        placeholderPanel.repaint();
    }

    public void addCheckoutScreenButtonActionListener(ActionListener l){
        nav.addCheckoutScreenButtonActionListener(l);
    }

    public void addReturnScreenButtonActionListener(ActionListener l){
        nav.addReturnScreenButtonActionListener(l);
    }

    public void addViewTransactionsScreenButtonActionListener(ActionListener l){
        nav.addViewTransactionsScreenButtonActionListener(l);
    }

    public void addCheckoutButtonActionListener(ActionListener l){
        checkoutEquipmentScreen.addCheckoutButtonActionListener(l);
    }

    public void addReturnButtonActionListener(ActionListener l){
        returnEquipmentScreen.addReturnButtonActionListener(l);
    }

}
