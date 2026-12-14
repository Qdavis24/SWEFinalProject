package Ui.Customer_Dashboard;

import Ui.Shared.BaseView;
import Ui.Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentScreen;
import Ui.Customer_Dashboard.ReturnEquipmentScreen.ReturnEquipmentScreen;
import Ui.Customer_Dashboard.TransactionHistoryScreen.ViewTransactionsScreen;

import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerView extends BaseView {
    private CustomerNavBar nav;

    public CheckoutEquipmentScreen checkoutEquipmentScreen;

    public ReturnEquipmentScreen returnEquipmentScreen;

    public ViewTransactionsScreen viewTransactionsScreen;

    public CustomerView() {
        nav = new CustomerNavBar();

        checkoutEquipmentScreen = new CheckoutEquipmentScreen();
        returnEquipmentScreen = new ReturnEquipmentScreen();
        viewTransactionsScreen = new ViewTransactionsScreen();

        initUi();
    }

    @Override
    public void initUi() {
        super.initUi();
        add(nav, BorderLayout.NORTH);
        switchPanel(checkoutEquipmentScreen);
    }

    public void addCheckoutScreenButtonActionListener(ActionListener l) {
        nav.addCheckoutScreenButtonActionListener(l);
    }

    public void addReturnScreenButtonActionListener(ActionListener l) {
        nav.addReturnScreenButtonActionListener(l);
    }

    public void addViewTransactionsScreenButtonActionListener(ActionListener l) {
        nav.addViewTransactionsScreenButtonActionListener(l);
    }

    public void addCheckoutButtonActionListener(ActionListener l) {
        checkoutEquipmentScreen.addCheckoutButtonActionListener(l);
    }

    public void addReturnButtonActionListener(ActionListener l) {
        returnEquipmentScreen.addReturnButtonActionListener(l);
    }

}
