package Ui.Customer_Dashboard.TransactionHistoryScreen;

import Transaction.Transaction;

import javax.swing.*;

public class TransactionListItem extends JPanel{
    private Transaction t;
    private JLabel nameLabel;

    private JLabel checkedOutDateLabel;
    private JLabel expectedReturnDateLabel;

    private JLabel returnDateLabel;

    public TransactionListItem(Transaction t){
        this.t = t;
        nameLabel = new JLabel("Name: " + t.getEquipment().getName());
        expectedReturnDateLabel = new JLabel("Expected Return: " + t.getExpectedReturnDate());
        checkedOutDateLabel = new JLabel("Checked out at: " + t.getCheckoutDate());
        returnDateLabel = new JLabel("Returned at: " + t.getReturnDate());

        initUi();
    }

    public void initUi(){
        add(nameLabel);
        add(expectedReturnDateLabel);
        add(checkedOutDateLabel);
        add(returnDateLabel);
    }

}
