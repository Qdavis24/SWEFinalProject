package Customer_Dashboard;

import Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentListItem;
import Equipment.Equipment;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.annotation.Target;

import Equipment.EquipmentModel;
import Transaction.Transaction;
import Transaction.TransactionModel;
import User.User;

public class CustomerViewController {

    // Nav listeners ----------------------------------------------------------------------------------------------
    // these focus solely on changing out the placeholder panel with the correct panel based on button click in nav
    public class CheckoutScreenButtonActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            customerView.switchPanel(customerView.checkoutEquipmentScreen);
        }
    }
    public class ReturnScreenButtonActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            customerView.switchPanel(customerView.returnEquipmentScreen);
        }
    }

    // Checkout Screen Action Listeners ------------------------------------------------------------------------------
    // these focus on functionality the checkout screen should be able to perform
    public class CheckoutButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton checkoutButton = (JButton) e.getSource();
            CheckoutEquipmentListItem equipmentListItem = (CheckoutEquipmentListItem) checkoutButton.getParent();
            Equipment equipment = equipmentListItem.getE();
            try{
                equipment.setQuantityAvailable(equipment.getQuantityAvailable()-1);
                equipmentModel.updateEquipment(equipment);
                customerView.checkoutEquipmentScreen.provideEquipmentCollection(equipmentModel.getAllAvailableEquipment());
                Transaction newTransaction = new Transaction(new User("quinn", User.Role.REGULAR), equipment, customerView.checkoutEquipmentScreen.getReturnDate());
                TransactionModel.addTransaction(newTransaction);
            } catch (IllegalArgumentException ex){
                System.out.println("Equipment is already at zero");
            }
        }
    }
    private CustomerView customerView;

    private EquipmentModel equipmentModel = new EquipmentModel();

    private TransactionModel transactionModel = new TransactionModel();


    public CustomerViewController(CustomerView customerView){
        this.customerView = customerView;

        this.customerView.addCheckoutScreenButtonActionListener(new CheckoutScreenButtonActionListener());
        this.customerView.addCheckoutButtonActionListener(new CheckoutButtonActionListener());

        this.customerView.checkoutEquipmentScreen.provideEquipmentCollection(equipmentModel.getAllAvailableEquipment());
    }

}
