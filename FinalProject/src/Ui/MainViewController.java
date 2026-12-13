package Ui;

import Auth.Auth;
import Customer.*;
import Ui.Customer_Dashboard.CustomerView;
import Ui.Customer_Dashboard.CustomerViewController;
import User.*;

import Ui.Admin_Dashboard.AdminView;
import Ui.Admin_Dashboard.AdminViewController;

import javax.security.sasl.AuthenticationException;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainViewController {

    class LogoutButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Auth.logout();
            view.toggleLogoutButton(false);
            view.loginScreen.clearFields();
            view.switchPanel(view.loginScreen);
        }
    }
    class LoginButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.loginScreen.getUsername();
            String password = view.loginScreen.getPassword();
            try {
                User user = Auth.loginUser(username, password);
                switch (user.getRole()) {
                    case REGULAR -> {
                        var customer = CustomerModel.getCustomerByUser(user);
                        showCustomerDashboard(customer);
                    }
                    case ADMIN -> {
                        showAdminDashboard();
                    }
                }
            } catch (AuthenticationException ex) {
                view.showError(ex.getMessage());
            }
        }
    }

    class CreateAccountButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.loginScreen.getUsername();
            String password = view.loginScreen.getPassword();
            try {
                User newUser = Auth.createUser(username, password, User.Role.REGULAR);
                Customer newCustomer = new Customer(newUser);
                newCustomer.setId(CustomerModel.addCustomer(newCustomer));
                showCustomerDashboard(newCustomer);
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
        }
    }

    class LogoutActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.switchPanel(view.loginScreen);
        }
    }

    private MainView view;

    private CustomerModel customerModel = new CustomerModel();

    public MainViewController(MainView view) {
        this.view = view;
        view.initUi();

        view.addLoginButtonActionListener(new LoginButtonActionListener());
        view.addCreateAccountButtonActionListener(new CreateAccountButtonActionListener());
        view.addLogoutButtonActionListener(new LogoutButtonActionListener());
    }

    private void showAdminDashboard() {
        var adminView = new AdminView();
        var adminController = new AdminViewController(adminView);
        view.switchPanel(adminView);
        view.toggleLogoutButton(true);
    }

    private void showCustomerDashboard(Customer customer) {
        var customerView = new CustomerView();
        var customerController = new CustomerViewController(customer, customerView);
        view.switchPanel(customerView);
        view.toggleLogoutButton(true);
    }
}
