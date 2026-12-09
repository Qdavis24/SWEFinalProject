package Admin_Dashboard;

import Admin_Dashboard.Screens.EquipmentScreen;
import Admin_Dashboard.Screens.TransactionScreen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AdminView extends JPanel {

    public static final int WIDTH = 500;
    public static final int HEIGHT = 700;
    private final int errorMsgDuration = 3000;
    private Nav nav;
    private JPanel placeholderPanel;

    private JLabel errorMsgLabel;

    private Timer errorMsgTimer;

    //public ViewTransactionsPanel viewTransactionsPanel;
    public EquipmentScreen equipmentScreen;

    public TransactionScreen transactionScreen;

    public AdminView(){
        nav = new Nav();
        placeholderPanel = new JPanel();
        errorMsgLabel = new JLabel();

        errorMsgTimer = new Timer(errorMsgDuration, e -> errorMsgLabel.setText(""));
        errorMsgTimer.setRepeats(false);

        equipmentScreen = new EquipmentScreen();
        transactionScreen = new TransactionScreen();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        placeholderPanel.setLayout(new BorderLayout());
        add(nav, BorderLayout.NORTH);
        add(placeholderPanel, BorderLayout.CENTER);
        errorMsgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(errorMsgLabel, BorderLayout.SOUTH);

        nav.initUi();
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

    public void addViewEquipmentButtonActionListener(ActionListener l){
        nav.addViewEquipmentButtonActionListener(l);
    }
    public void addViewTransactionsButtonActionListener(ActionListener l){
        nav.addViewTransactionsButtonActionListener(l);
    }

    // add equipment panel action listener propagations
    public void addSubmitButtonActionListener(ActionListener l){
        equipmentScreen.addSubmitButtonActionListener(l);
    }



}
