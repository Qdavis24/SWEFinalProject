package Ui.Customer_Dashboard;

import Customer.Customer;
import Ui.Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentListItem;
import Ui.Customer_Dashboard.ReturnEquipmentScreen.ReturnEquipmentListItem;
import Equipment.Equipment;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import Equipment.EquipmentModel;
import Transaction.Transaction;
import Transaction.TransactionModel;

public class CustomerViewController {

    // Nav listeners ----------------------------------------------------------------------------------------------
    // these focus solely on changing out the placeholder panel with the correct panel based on button click in nav
    private class CheckoutScreenButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            customerView.checkoutEquipmentScreen.provideEquipmentCollection(EquipmentModel.getAllAvailableEquipment());
            customerView.switchPanel(customerView.checkoutEquipmentScreen);
        }
    }
    private class ReturnScreenButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            customerView.returnEquipmentScreen.provideTransactionCollection(TransactionModel.getUnresolvedTransactionsByCustomer(signedInCustomer));
            customerView.switchPanel(customerView.returnEquipmentScreen);
        }
    }

    private class ViewTransactionsScreenButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            customerView.viewTransactionsScreen.provideTransactionCollection(TransactionModel.getTransactionsByCustomer(signedInCustomer));
            customerView.switchPanel(customerView.viewTransactionsScreen);
        }
    }

    // Checkout Screen Action Listeners ------------------------------------------------------------------------------
    // these focus on functionality the checkout screen should be able to perform
    private class CheckoutButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton checkoutButton = (JButton) e.getSource();
            CheckoutEquipmentListItem equipmentListItem = (CheckoutEquipmentListItem) checkoutButton.getParent();
            Equipment equipment = equipmentListItem.getE();
            try{
                equipment.setQuantityAvailable(equipment.getQuantityAvailable()-1);
                equipmentModel.updateEquipment(equipment);

                Transaction newTransaction = new Transaction(signedInCustomer, equipment, customerView.checkoutEquipmentScreen.getReturnDate());
                TransactionModel.addTransaction(newTransaction);

                customerView.checkoutEquipmentScreen.provideEquipmentCollection(equipmentModel.getAllAvailableEquipment());
                customerView.showMsg("Succesfully checked out "+equipment.getName(), true);
            } catch (IllegalArgumentException ex){
                customerView.showMsg(ex.getMessage(), false);
            }
        }
    }

    // Return Screen Action Listeners ------------------------------------------------------------------------------
    // these focus on functionality the return screen should be able to perform
    private class ReturnButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton returnButton = (JButton) e.getSource();
            ReturnEquipmentListItem equipmentListItem = (ReturnEquipmentListItem) returnButton.getParent();
            Transaction transaction = equipmentListItem.getT();
            try{
                transaction.setReturnDate(LocalDate.now());
                TransactionModel.markReturned(transaction);

                var equipment = transaction.getEquipment();
                equipment.setQuantityAvailable(equipment.getQuantityAvailable() + 1);
                EquipmentModel.updateEquipment(equipment);

                customerView.returnEquipmentScreen.provideTransactionCollection(TransactionModel.getUnresolvedTransactionsByCustomer(signedInCustomer));
                customerView.showMsg("Succesfully returned "+equipment.getName(), true);
            } catch (IllegalArgumentException ex){
                customerView.showMsg(ex.getMessage(), false);
            }
        }
    }
    private Customer signedInCustomer;
    private CustomerView customerView;

    private EquipmentModel equipmentModel = new EquipmentModel();

    private TransactionModel transactionModel = new TransactionModel();


    public CustomerViewController(Customer signedInCustomer, CustomerView customerView){
        this.customerView = customerView;
        this.signedInCustomer = signedInCustomer;

        this.customerView.addCheckoutScreenButtonActionListener(new CheckoutScreenButtonActionListener());
        this.customerView.addReturnScreenButtonActionListener(new ReturnScreenButtonActionListener());
        this.customerView.addViewTransactionsScreenButtonActionListener(new ViewTransactionsScreenButtonActionListener());

        this.customerView.addCheckoutButtonActionListener(new CheckoutButtonActionListener());
        this.customerView.addReturnButtonActionListener(new ReturnButtonActionListener());

        this.customerView.checkoutEquipmentScreen.provideEquipmentCollection(equipmentModel.getAllAvailableEquipment());
        this.customerView.returnEquipmentScreen.provideTransactionCollection(TransactionModel.getUnresolvedTransactionsByCustomer(signedInCustomer));
    }

}
