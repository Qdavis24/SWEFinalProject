package Customer_Dashboard.CheckoutEquipmentScreen;

import Admin_Dashboard.Screens.EquipmentScreenComponents.EquipmentListItem;
import Equipment.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class CheckoutEquipmentScreen extends JPanel {
    private JScrollPane equipmentScrollPane;
    private JPanel equipmentList;

    private JPanel returnDateSpinnerContainer;

    private JLabel dateLabel;
    private JSpinner dateSpinner;
    private SpinnerDateModel dateModel;
    private JSpinner.DateEditor editor;
    private ActionListener checkoutButtonActionListener;

    public CheckoutEquipmentScreen(){
        dateLabel = new JLabel("Expected Return Date: ");
        returnDateSpinnerContainer = new JPanel();
        equipmentScrollPane = new JScrollPane();
        equipmentList = new JPanel();
        dateModel = new SpinnerDateModel(new Date(), null, null, Calendar.MONTH);
        dateSpinner = new JSpinner(dateModel);
        editor = new JSpinner.DateEditor(dateSpinner, "MM/dd/yy");
        dateSpinner.setEditor(editor);

        initUi();
    }

    public void initUi(){
        setLayout(new BorderLayout());
        equipmentList.setLayout(new BoxLayout(equipmentList, BoxLayout.Y_AXIS));

        add(returnDateSpinnerContainer, BorderLayout.NORTH);
        returnDateSpinnerContainer.add(dateLabel);
        returnDateSpinnerContainer.add(dateSpinner);
        add(equipmentScrollPane, BorderLayout.CENTER);
        equipmentScrollPane.setViewportView(equipmentList);
    }

    public LocalDate getReturnDate(){
        return LocalDate.ofInstant(dateModel.getDate().toInstant(), ZoneId.systemDefault());
    }

    public void provideEquipmentCollection(ArrayList<Equipment> equipment){
        equipmentList.removeAll();
        for (Equipment e : equipment){
            CheckoutEquipmentListItem newCheckoutEquipmentListItem = new CheckoutEquipmentListItem(e);
            newCheckoutEquipmentListItem.setCheckoutButtonActionListener(checkoutButtonActionListener);
            equipmentList.add(newCheckoutEquipmentListItem);
        }
        equipmentList.revalidate();
        equipmentList.repaint();
    }

    public void addCheckoutButtonActionListener(ActionListener l){
        checkoutButtonActionListener = l;
    }

}
