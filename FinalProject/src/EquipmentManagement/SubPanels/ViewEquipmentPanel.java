package EquipmentManagement.SubPanels;

import Equipment.Equipment;
import EquipmentManagement.EquipmentRowPanel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ViewEquipmentPanel extends JPanel {
    private JScrollPane equipmentScrollPane;

    private JPanel equipmentContainer;

    private ArrayList<EquipmentRowPanel> equipmentRowPanels = new ArrayList<>();

    private ActionListener editButtonActionListener;

    private ActionListener deleteButtonActionListener;

    public ViewEquipmentPanel(){
        equipmentContainer = new JPanel();
        equipmentScrollPane = new JScrollPane(equipmentContainer);
        initUi();
    }

    // setters (must run before we provide equipment collection)
    public void addEditButtonActionListener(ActionListener editButtonActionListener) {
        this.editButtonActionListener = editButtonActionListener;
    }

    public void addDeleteButtonActionListener(ActionListener deleteButtonActionListener) {
        this.deleteButtonActionListener = deleteButtonActionListener;
    }
    public void initUi(){
        equipmentContainer.setLayout(new BoxLayout(equipmentContainer, BoxLayout.Y_AXIS));
        add(equipmentScrollPane);
    }

    public void provideEquipment(ArrayList<Equipment> equipment){
        equipmentContainer.removeAll();
        equipmentRowPanels.clear();
        for(Equipment e : equipment){
            var newRow = new EquipmentRowPanel(e);
            newRow.initUi();
            newRow.addEditButtonActionListener(editButtonActionListener);
            newRow.addDeleteButtonActionListener(deleteButtonActionListener);
            equipmentContainer.add(newRow);
            equipmentRowPanels.add(newRow);
        }
        equipmentContainer.revalidate();
        equipmentContainer.repaint();
    }
}
