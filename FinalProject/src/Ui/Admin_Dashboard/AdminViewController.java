package Ui.Admin_Dashboard;

import Ui.Admin_Dashboard.Screens.EquipmentScreenComponents.EquipmentListItem;
import Equipment.Equipment;
import Equipment.EquipmentModel;
import Ui.Admin_Dashboard.Screens.EquipmentScreenComponents.EquipmentForm;
import Transaction.TransactionModel;
import User.UserModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminViewController {

    // Nav listeners ----------------------------------------------------------------------------------------------
    // these focus solely on changing out the placeholder panel with the correct panel based on button click in nav
    private class ViewEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            adminView.equipmentScreen.provideEquipmentCollection(EquipmentModel.allEquipment);
            adminView.switchPanel(adminView.equipmentScreen);
        }
    }

    private class ViewTransactionsActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            adminView.transactionScreen.provideTransactionCollection(TransactionModel.getAllTransactions());
            adminView.switchPanel(adminView.transactionScreen);
        }
    }

    // Equipment Screen listeners ------------------------------------------------------------------------------------
    // these focus on functionality that equipment screen provides the user
    // https://stackoverflow.com/questions/22162257/how-to-determine-the-event-source-in-an-actionlistener
    private class DeleteButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton) e.getSource();
            EquipmentListItem equipmentRow = (EquipmentListItem) button.getParent();
            Equipment equipment = equipmentRow.getEquipment();
            equipmentModel.deleteEquipment(equipment);
            adminView.equipmentScreen.provideEquipmentCollection(EquipmentModel.getAllEquipment());
        }
    }

    private class EditButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton) e.getSource();
            EquipmentListItem equipmentRow = (EquipmentListItem) button.getParent();
            Equipment equipment = equipmentRow.getEquipment();
            adminView.equipmentScreen.equipmentForm.mode = EquipmentForm.FormMode.EDIT;
            adminView.equipmentScreen.equipmentForm.setEquipment(equipment);
        }
    }
    private class SubmitButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                JButton button = (JButton) e.getSource();
                EquipmentForm form = (EquipmentForm) button.getParent();
                switch(form.mode){
                    case EDIT -> {
                        var equipment = new Equipment(form.getEquipment().getId(), form.getEquipmentName(), form.getEquipmentCount());
                        EquipmentModel.updateEquipment(equipment);
                        adminView.showMsg("Edited " + equipment.getName() + " successfully!", true);
                    } case CREATE -> {
                        var equipment = new Equipment(form.getEquipmentName(), form.getEquipmentCount());
                        EquipmentModel.addEquipment(equipment);
                        adminView.showMsg("Added " + equipment.getName() + " successfully!", true);
                    }
                }
                form.clearForm();
                adminView.equipmentScreen.provideEquipmentCollection(EquipmentModel.allEquipment);
            }catch (IllegalArgumentException ex){
                adminView.showMsg(ex.getMessage(), false);
            }catch (RuntimeException rEx){
                adminView.showMsg(rEx.getMessage(), false);
            }
        }
    }

    private AdminView adminView;
    private EquipmentModel equipmentModel = new EquipmentModel();
    private UserModel userModel = new UserModel();
    private TransactionModel transactionModel = new TransactionModel();

    public AdminViewController(AdminView adminView) {
        this.adminView = adminView;
        this.adminView.equipmentScreen.provideEquipmentCollection(EquipmentModel.allEquipment);

        adminView.addViewEquipmentButtonActionListener(new ViewEquipmentActionListener());
        adminView.addViewTransactionsButtonActionListener(new ViewTransactionsActionListener());

        adminView.equipmentScreen.addSubmitButtonActionListener(new SubmitButtonActionListener());
        adminView.equipmentScreen.addDeleteButtonActionListener(new DeleteButtonActionListener());
        adminView.equipmentScreen.addEditButtonActionListener(new EditButtonActionListener());
    }
}
