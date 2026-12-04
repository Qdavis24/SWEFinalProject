package EquipmentManagement;

import Equipment.Equipment;
import Equipment.EquipmentModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EquipmentManagementController {

    // nav listeners
    // these focus solely on changing out the placeholder panel with the correct panel based on button click in nav

    private class AddEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            equipmentManagementPanel.switchPanel(equipmentManagementPanel.addEquipmentPanel);
        }
    }

    private class ViewEquipmentActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            equipmentManagementPanel.viewEquipmentPanel.provideEquipment(EquipmentModel.allEquipment);
            equipmentManagementPanel.switchPanel(equipmentManagementPanel.viewEquipmentPanel);
        }
    }

    // add Equipment listeners
    // these focus on defining what should happen when a event occurs inside of the add equipment panel

    private class SubmitEquipmentActionListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            var newEquipment = equipmentManagementPanel.addEquipmentPanel.getEquipment();
            EquipmentModel.addEquipment(newEquipment);
            equipmentManagementPanel.viewEquipmentPanel.provideEquipment(EquipmentModel.allEquipment);
        }
    }

    private class ViewTransactionsActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

        }
    }
    private EquipmentManagementPanel equipmentManagementPanel;

    private EquipmentModel equipmentModel = new EquipmentModel();

    public EquipmentManagementController(EquipmentManagementPanel equipmentManagementPanel){
        this.equipmentManagementPanel = equipmentManagementPanel;
        equipmentManagementPanel.addAddEquipmentButtonActionListener(new AddEquipmentActionListener());
        equipmentManagementPanel.addViewEquipmentButtonActionListener(new ViewEquipmentActionListener());
        equipmentManagementPanel.addEquipmentPanel.addSubmitButtonActionListener(new SubmitEquipmentActionListener());
    }
}
