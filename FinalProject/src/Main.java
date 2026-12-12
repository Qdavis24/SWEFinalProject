import Admin_Dashboard.AdminViewController;
import Admin_Dashboard.AdminView;
import Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentScreen;
import Customer_Dashboard.CustomerView;
import Customer_Dashboard.CustomerViewController;
import Equipment.EquipmentModel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var view = new CustomerView();
        var controller = new CustomerViewController(view);

        var jFrame = new JFrame();
        jFrame.add(view, BorderLayout.CENTER);
        jFrame.setSize(600, 500);
        jFrame.setVisible(true);
    }
}
