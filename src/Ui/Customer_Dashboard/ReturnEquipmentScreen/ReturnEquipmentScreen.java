package Ui.Customer_Dashboard.ReturnEquipmentScreen;

import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ReturnEquipmentScreen extends JPanel {
    private JScrollPane transactionScrollPane;
    private JPanel transactionList;
    private ActionListener returnButtonActionListener;

    public ReturnEquipmentScreen(){
        transactionScrollPane = new JScrollPane();
        transactionList = new JPanel();

        initUi();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        transactionList.setLayout(new BoxLayout(transactionList, BoxLayout.Y_AXIS));

        add(transactionScrollPane, BorderLayout.CENTER);
        transactionScrollPane.setViewportView(transactionList);
    }

    public void provideTransactionCollection(ArrayList<Transaction> transactions){
        transactionList.removeAll();
        for (Transaction t : transactions){
            ReturnEquipmentListItem newReturnEquipmentListItem = new ReturnEquipmentListItem(t);
            newReturnEquipmentListItem.setReturnButtonActionListener(returnButtonActionListener);
            transactionList.add(newReturnEquipmentListItem);
        }
        transactionList.revalidate();
        transactionList.repaint();
    }

    public void addReturnButtonActionListener(ActionListener l){
        returnButtonActionListener = l;
    }
}
