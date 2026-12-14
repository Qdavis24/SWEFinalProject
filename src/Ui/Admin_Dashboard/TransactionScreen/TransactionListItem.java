package Ui.Admin_Dashboard.TransactionScreen;

import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;

public class TransactionListItem extends JPanel{
    private Transaction t;

    private JLabel borrowerNameLabel;
    private JLabel equipmentNameLabel;

    private JLabel checkedOutDateLabel;
    private JLabel expectedReturnDateLabel;

    private JLabel returnDateLabel;

    public TransactionListItem(Transaction t){
        this.t = t;
        borrowerNameLabel = new JLabel(t.getCustomer().getUser().getUsername());
        equipmentNameLabel = new JLabel(t.getEquipment().getName());
        expectedReturnDateLabel = new JLabel(t.getExpectedReturnDate().toString());
        checkedOutDateLabel = new JLabel(t.getCheckoutDate().toString());
        returnDateLabel = new JLabel((t.getReturnDate() == null) ? null : t.getReturnDate().toString());

        initUi();
    }

    public void initUi(){
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        add(new JLabel("Borrower Name: "));
        borrowerNameLabel.setPreferredSize( new Dimension(100, 50));
        add(borrowerNameLabel);
        add(new JLabel("Equipment Name: "));
        equipmentNameLabel.setPreferredSize(new Dimension(100, 50));
        add(equipmentNameLabel);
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
