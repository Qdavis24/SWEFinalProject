package Ui.Customer_Dashboard.ReturnEquipmentScreen;

import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ReturnEquipmentListItem extends JPanel{
    private Transaction t;
    private JLabel nameLabel;

    private JLabel expectedReturnDateLabel;
    private JButton returnButton;

    public ReturnEquipmentListItem(Transaction t){
        this.t = t;
        nameLabel = new JLabel(t.getEquipment().getName());
        expectedReturnDateLabel = new JLabel(t.getExpectedReturnDate().toString());
        returnButton = new JButton("Return");

        initUi();
    }

    public void initUi(){
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        add(new JLabel("Equipment Name: "));
        nameLabel.setPreferredSize(new Dimension(100, 50));
        add(nameLabel);
        add(new JLabel("Expected Return Date: "));
        expectedReturnDateLabel.setPreferredSize(new Dimension(100, 50));
        add(expectedReturnDateLabel);
        add(returnButton);
    }

    public Transaction getT() {
        return t;
    }

    public void setReturnButtonActionListener(ActionListener l){
        returnButton.addActionListener(l);
    }
}
