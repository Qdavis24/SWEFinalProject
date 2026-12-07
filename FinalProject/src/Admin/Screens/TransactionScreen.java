package Admin.Screens;

import Admin.Screens.EquipmentScreenComponents.EquipmentListItem;
import Admin.Screens.TransactionScreenComponents.TransactionListItem;
import Equipment.Equipment;
import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TransactionScreen extends JPanel {
    private JPanel transactionListContainer;
    private JScrollPane transactionScrollPane;

    public TransactionScreen(){
        transactionListContainer = new JPanel();
        transactionScrollPane = new JScrollPane();
        initUi();
    }

    public void initUi(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(transactionScrollPane);
        transactionScrollPane.setPreferredSize(new Dimension(600, 400));
        transactionListContainer.setLayout(new BoxLayout(transactionListContainer, BoxLayout.Y_AXIS));
        transactionScrollPane.setViewportView(transactionListContainer);
    }

    public void provideTransactionCollection(ArrayList<Transaction> transactions){
        transactionListContainer.removeAll();

        for(Transaction t : transactions){
            var newRow = new TransactionListItem(t);
            transactionListContainer.add(newRow);
        }
        transactionListContainer.revalidate();
        transactionListContainer.repaint();
    }
}
