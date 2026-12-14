package Ui.Admin_Dashboard;

import Ui.Admin_Dashboard.ManageEquipmentScreen.EquipmentScreen;
import Ui.Admin_Dashboard.TransactionScreen.TransactionScreen;
import Ui.Shared.BaseView;

import java.awt.*;
import java.awt.event.ActionListener;

public class AdminView extends BaseView {
    private AdminNavBar adminNavBar;

    //public ViewTransactionsPanel viewTransactionsPanel;
    public EquipmentScreen equipmentScreen;

    public TransactionScreen transactionScreen;

    public AdminView() {
        adminNavBar = new AdminNavBar();

        equipmentScreen = new EquipmentScreen();
        transactionScreen = new TransactionScreen();

        initUi();
    }

    @Override
    public void initUi() {
        super.initUi();
        add(adminNavBar, BorderLayout.NORTH);
        switchPanel(equipmentScreen);
    }

    public void addViewEquipmentButtonActionListener(ActionListener l) {
        adminNavBar.addViewEquipmentButtonActionListener(l);
    }

    public void addViewTransactionsButtonActionListener(ActionListener l) {
        adminNavBar.addViewTransactionsButtonActionListener(l);
    }

    // add equipment panel action listener propagations
    public void addSubmitButtonActionListener(ActionListener l) {
        equipmentScreen.addSubmitButtonActionListener(l);
    }

}
