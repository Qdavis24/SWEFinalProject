package Customer_Dashboard.ReturnEquipmentScreen;

import Equipment.Equipment;
import Transaction.Transaction;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ReturnEquipmentListItem extends JPanel{
    private Transaction t;
    private JLabel nameLabel;

    private JLabel expectedReturnDateLabel;
    private JButton returnButton;

    public ReturnEquipmentListItem(Transaction t){
        this.t = t;
        nameLabel = new JLabel("Name: " + t.getEquipment().getName());
        expectedReturnDateLabel = new JLabel("Expected Return: " + t.getExpectedReturnDate());
        returnButton = new JButton("Return");

        initUi();
    }

    public void initUi(){
        add(nameLabel);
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
