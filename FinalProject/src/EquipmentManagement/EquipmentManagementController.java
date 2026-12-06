package EquipmentManagement;

import Equipment.Equipment;
import Equipment.EquipmentModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class EquipmentManagementController {

    // nav listeners
    // these focus solely on changing out the placeholder panel with the correct panel based on button click in nav

    private class AddEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            equipmentManagementView.switchPanel(equipmentManagementView.addEquipmentPanel);
        }
    }

    private class ViewEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            equipmentManagementView.viewEquipmentPanel.provideEquipment(EquipmentModel.allEquipment);
            equipmentManagementView.switchPanel(equipmentManagementView.viewEquipmentPanel);
        }
    }

    // add Equipment listeners
    // these focus on defining what should happen when an event occurs inside of the add equipment panel

    private class SubmitEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                var newEquipment = new Equipment(equipmentManagementView.addEquipmentPanel.getEquipmentName(), equipmentManagementView.addEquipmentPanel.getEquipmentCount());
                EquipmentModel.addEquipment(newEquipment);
                equipmentManagementView.viewEquipmentPanel.provideEquipment(EquipmentModel.allEquipment);
                equipmentManagementView.addEquipmentPanel.setEquipmentCount(0);
                equipmentManagementView.addEquipmentPanel.setEquipmentName("");
                equipmentManagementView.showMsg("Added " + newEquipment.getName() + " succesfully!", true);
            }catch (IllegalArgumentException ex){
                equipmentManagementView.showMsg(ex.getMessage(), false);
            }catch (RuntimeException rEx){
                equipmentManagementView.showMsg(rEx.getMessage(), false);
            }
        }
    }

    private class ViewTransactionsActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

        }
    }

    private EquipmentManagementView equipmentManagementView;

    private EquipmentModel equipmentModel = new EquipmentModel();

    public EquipmentManagementController(EquipmentManagementView equipmentManagementView) {
        this.equipmentManagementView = equipmentManagementView;
        equipmentManagementView.addAddEquipmentButtonActionListener(new AddEquipmentActionListener());
        equipmentManagementView.addViewEquipmentButtonActionListener(new ViewEquipmentActionListener());
        equipmentManagementView.addEquipmentPanel.addSubmitButtonActionListener(new SubmitEquipmentActionListener());
    }
}
