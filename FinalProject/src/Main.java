import Customer.Customer;
import Ui.Customer_Dashboard.CustomerView;
import Ui.Customer_Dashboard.CustomerViewController;
import Equipment.Equipment;
import Equipment.EquipmentModel;
import Ui.MainView;
import Ui.MainViewController;
import User.User;
import User.UserModel;
import Customer.CustomerModel;

import Auth.Auth;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var view = new MainView();
        var controller = new MainViewController(view);
        var jFrame = new JFrame();
        jFrame.add(view, BorderLayout.CENTER);
        jFrame.setSize(900, 500);
        jFrame.setVisible(true);
    }
}
