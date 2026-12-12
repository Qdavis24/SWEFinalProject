import Admin_Dashboard.AdminViewController;
import Admin_Dashboard.AdminView;
import Customer.Customer;
import Customer_Dashboard.CheckoutEquipmentScreen.CheckoutEquipmentScreen;
import Customer_Dashboard.CustomerView;
import Customer_Dashboard.CustomerViewController;
import Equipment.Equipment;
import Equipment.EquipmentModel;
import User.User;
import User.UserModel;
import Customer.CustomerModel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var userModel = new UserModel();
        var customerModel = new CustomerModel();
        var equipmentModel = new EquipmentModel();

        equipmentModel.addEquipment(new Equipment("Wrench", 10));

        var testUser = new User("quinn", "password", User.Role.REGULAR);
        UserModel.addUser(testUser);
        var users = UserModel.getAllUsers();
        var user = users.get(0);

        var testCustomer = new Customer(user);
        CustomerModel.addCustomer(testCustomer);
        var customers = CustomerModel.getAllCustomers();
        var customer = customers.get(0);

        var view = new CustomerView();
        var controller = new CustomerViewController(customer, view);

        var jFrame = new JFrame();
        jFrame.add(view, BorderLayout.CENTER);
        jFrame.setSize(600, 500);
        jFrame.setVisible(true);
    }
}
