package Customer_Dashboard;

import javax.swing.*;
import java.awt.event.ActionListener;

public class NavBar extends JPanel {
    private JButton checkoutScreenButton;
    private JButton returnEquipmentScreenButton;

    public NavBar(){
        checkoutScreenButton = new JButton("Checkout");
        returnEquipmentScreenButton = new JButton("Return");

        initUi();
    }

    public void initUi(){
        add(checkoutScreenButton);
        add(returnEquipmentScreenButton);
    }
    public void addCheckoutScreenButtonActionListener(ActionListener l) {
        checkoutScreenButton.addActionListener(l);
    }

    public void addReturnScreenButtonActionListener(ActionListener l){
        returnEquipmentScreenButton.addActionListener(l);
    }
}
