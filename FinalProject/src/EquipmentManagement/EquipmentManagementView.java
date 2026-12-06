package EquipmentManagement;

import EquipmentManagement.SubPanels.AddEquipmentPanel;
import EquipmentManagement.SubPanels.NavPanel;
import EquipmentManagement.SubPanels.ViewEquipmentPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentManagementView extends JPanel {
    private final int errorMsgDuration = 3000;
    private NavPanel navPanel;
    private JPanel placeholderPanel;

    private JLabel errorMsgLabel;

    private Timer errorMsgTimer;

    public AddEquipmentPanel addEquipmentPanel;
    //public ViewTransactionsPanel viewTransactionsPanel;
    public ViewEquipmentPanel viewEquipmentPanel;

    public EquipmentManagementView(){
        navPanel = new NavPanel();
        placeholderPanel = new JPanel();
        errorMsgLabel = new JLabel();

        errorMsgTimer = new Timer(errorMsgDuration, e -> errorMsgLabel.setText(""));
        errorMsgTimer.setRepeats(false);

        addEquipmentPanel = new AddEquipmentPanel();
        viewEquipmentPanel = new ViewEquipmentPanel();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        add(navPanel, BorderLayout.NORTH);
        add(placeholderPanel, BorderLayout.CENTER);
        errorMsgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(errorMsgLabel, BorderLayout.SOUTH);

        navPanel.initUi();
    }

    public void showMsg(String e, boolean success){
        if (success) errorMsgLabel.setForeground(Color.GREEN); else errorMsgLabel.setForeground(Color.RED);
        errorMsgLabel.setText(e);
        errorMsgTimer.restart();
    }


    public void switchPanel(JPanel panel){
        placeholderPanel.removeAll();
        placeholderPanel.add(panel, BorderLayout.CENTER);
        placeholderPanel.revalidate();
        placeholderPanel.repaint();
    }

    // nav panel action listener propagation
    public void addAddEquipmentButtonActionListener(ActionListener l){
        navPanel.addAddEquipmentButtonActionListener(l);
    }
    public void addViewEquipmentButtonActionListener(ActionListener l){
        navPanel.addViewEquipmentButtonActionListener(l);
    }
    public void addViewTransactionsButtonActionListener(ActionListener l){
        navPanel.addViewTransactionsButtonActionListener(l);
    }

    // add equipment panel action listener propagations
    public void addSubmitButtonActionListener(ActionListener l){
        addEquipmentPanel.addSubmitButtonActionListener(l);
    }



}
