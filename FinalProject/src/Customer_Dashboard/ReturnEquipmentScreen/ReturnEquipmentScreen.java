package Customer_Dashboard.ReturnEquipmentScreen;

import Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentListItem;
import Equipment.Equipment;
import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class ReturnEquipmentScreen extends JPanel {
    private JScrollPane equipmentScrollPane;
    private JPanel equipmentList;
    private ActionListener returnButtonActionListener;

    public ReturnEquipmentScreen(){
        equipmentScrollPane = new JScrollPane();
        equipmentList = new JPanel();

        initUi();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        equipmentList.setLayout(new BoxLayout(equipmentList, BoxLayout.Y_AXIS));

        add(equipmentScrollPane, BorderLayout.CENTER);
        equipmentScrollPane.setViewportView(equipmentList);
    }

    public void provideTransactionCollection(ArrayList<Transaction> transactions){
        equipmentList.removeAll();
        for (Transaction t : transactions){
            ReturnEquipmentListItem newReturnEquipmentListItem = new ReturnEquipmentListItem(t);
            newReturnEquipmentListItem.setReturnButtonActionListener(returnButtonActionListener);
            equipmentList.add(newReturnEquipmentListItem);
        }
        equipmentList.revalidate();
        equipmentList.repaint();
    }

    public void addCheckoutButtonActionListener(ActionListener l){
        returnButtonActionListener = l;
    }
}
