package Admin.Screens.TransactionScreenComponents;

import Equipment.Equipment;
import Transaction.Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;

public class TransactionListItem extends JPanel{
    private JLabel borrowerNameLabel;

    private JLabel equipmentNameLabel;

    private JLabel checkoutDateLabel;

    private JLabel returnDateLabel;

    private Transaction t;

    public TransactionListItem(Transaction t) {
        this.t = t;
        borrowerNameLabel = new JLabel();
        equipmentNameLabel = new JLabel();
        checkoutDateLabel = new JLabel();
        returnDateLabel = new JLabel();
        initUi();
    }

    public void initUi() {
        add(borrowerNameLabel);
        add(equipmentNameLabel);
        add(checkoutDateLabel);
        add(returnDateLabel);
        setMaximumSize(new Dimension(400, 50));
        borrowerNameLabel.setText("fix later");
        equipmentNameLabel.setText(t.getEquipment().getName());
        checkoutDateLabel.setText(t.getCheckoutDate().format(DateTimeFormatter.ISO_DATE));
        returnDateLabel.setText(t.getReturnDate() != null ? t.getReturnDate().format(DateTimeFormatter.ISO_DATE) : t.getExpectedReturnDate().format(DateTimeFormatter.ISO_DATE));
    }


}
