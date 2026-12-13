package Ui.Admin_Dashboard.Screens.EquipmentScreenComponents;

import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class EquipmentList extends JScrollPane {
    private JPanel equipmentListContainer;

    private ArrayList<EquipmentListItem> equipmentListItems = new ArrayList<>();

    private ActionListener editButtonActionListener;

    private ActionListener deleteButtonActionListener;

    public EquipmentList(){
        equipmentListContainer = new JPanel();
        initUi();
    }

    public void initUi(){
        setPreferredSize(new Dimension(600, 400));
        equipmentListContainer.setLayout(new BoxLayout(equipmentListContainer, BoxLayout.Y_AXIS));
        setViewportView(equipmentListContainer);
    }

    public void provideEquipment(ArrayList<Equipment> equipment){
        equipmentListContainer.removeAll();
        equipmentListItems.clear();
        for(Equipment e : equipment){
            var newRow = new EquipmentListItem(e);
            newRow.initUi();
            newRow.addEditButtonActionListener(editButtonActionListener);
            newRow.addDeleteButtonActionListener(deleteButtonActionListener);
            equipmentListContainer.add(newRow);
            equipmentListItems.add(newRow);
        }
        equipmentListContainer.revalidate();
        equipmentListContainer.repaint();
    }

    // action listener assignments (must run before we provide equipment collection)
    public void addEditButtonActionListener(ActionListener editButtonActionListener) {
        this.editButtonActionListener = editButtonActionListener;
    }

    public void addDeleteButtonActionListener(ActionListener deleteButtonActionListener) {
        this.deleteButtonActionListener = deleteButtonActionListener;
    }
}
