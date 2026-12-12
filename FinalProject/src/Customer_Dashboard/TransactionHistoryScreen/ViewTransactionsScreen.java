package Customer_Dashboard.TransactionHistoryScreen;

import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ViewTransactionsScreen extends JPanel {
    private JScrollPane transactionScrollPane;
    private JPanel transactionList;

    public ViewTransactionsScreen(){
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
            TransactionListItem newReturnEquipmentListItem = new TransactionListItem(t);
            transactionList.add(newReturnEquipmentListItem);
        }
        transactionList.revalidate();
        transactionList.repaint();
    }
}
