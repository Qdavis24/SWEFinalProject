package EquipmentManagement;

import javax.swing.*;
import javax.swing.text.View;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentManagementPanel extends JPanel {
    private NavPanel navPanel;
    private JPanel placeholderPanel;

    public AddEquipmentPanel addEquipmentPanel;
    //public ViewTransactionsPanel viewTransactionsPanel;
    public ViewEquipmentPanel viewEquipmentPanel;

    public EquipmentManagementPanel(){
        navPanel = new NavPanel();
        placeholderPanel = new JPanel();
        addEquipmentPanel = new AddEquipmentPanel();
        viewEquipmentPanel = new ViewEquipmentPanel();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        add(navPanel, BorderLayout.NORTH);
        add(placeholderPanel, BorderLayout.CENTER);
        navPanel.initUi();
    }

    public void switchPanel(JPanel panel){
        placeholderPanel.removeAll();
        placeholderPanel.add(panel, BorderLayout.CENTER);
        placeholderPanel.revalidate();
        placeholderPanel.repaint();
    }

    // nav action listener propagation
    public void addAddEquipmentButtonActionListener(ActionListener l){
        navPanel.addAddEquipmentButtonActionListener(l);
    }
    public void addViewEquipmentButtonActionListener(ActionListener l){
        navPanel.addViewEquipmentButtonActionListener(l);
    }
    public void addViewTransactionsButtonActionListener(ActionListener l){
        navPanel.addViewTransactionsButtonActionListener(l);
    }


}
