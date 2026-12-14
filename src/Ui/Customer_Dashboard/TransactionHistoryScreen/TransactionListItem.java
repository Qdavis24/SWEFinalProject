package Ui.Customer_Dashboard.TransactionHistoryScreen;

import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;

public class TransactionListItem extends JPanel{
    private Transaction t;
    private JLabel nameLabel;

    private JLabel checkedOutDateLabel;
    private JLabel expectedReturnDateLabel;

    private JLabel returnDateLabel;

    public TransactionListItem(Transaction t){
        this.t = t;
        nameLabel = new JLabel(t.getEquipment().getName());
        expectedReturnDateLabel = new JLabel(t.getExpectedReturnDate().toString());
        checkedOutDateLabel = new JLabel(t.getCheckoutDate().toString());
        returnDateLabel = new JLabel((t.getReturnDate() == null) ? null : t.getReturnDate().toString());

        initUi();
    }

    public void initUi(){
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        add(new JLabel("Equipment Name: "));
        nameLabel.setPreferredSize(new Dimension(100, 50));
        add(nameLabel);
        add(new JLabel("Checked Out Date: "));
        checkedOutDateLabel.setPreferredSize(new Dimension(100, 50));
        add(checkedOutDateLabel);
        add(new JLabel("Expected Return Date: "));
        expectedReturnDateLabel.setPreferredSize(new Dimension(100, 50));
        add(expectedReturnDateLabel);
        add(new JLabel("Date Returned: "));
        returnDateLabel.setPreferredSize(new Dimension(100, 50));
        add(returnDateLabel);
    }

}
