package Ui;

import Ui.Shared.BaseView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainView extends BaseView {
    private JButton logoutButton;
    public LoginScreen loginScreen;

    public MainView() {
        logoutButton = new JButton("Logout");
        loginScreen = new LoginScreen();
        initUi();
    }

    public void initUi() {
        super.initUi();
        add(logoutButton, BorderLayout.NORTH);
        switchPanel(loginScreen);
        toggleLogoutButton(false);
    }

    public void toggleLogoutButton(boolean on) {
        logoutButton.setVisible(on);
    }

    public void addLoginButtonActionListener(ActionListener l) {
        loginScreen.addLoginButtonActionListener(l);
    }

    public void addCreateAccountButtonActionListener(ActionListener l) {
        loginScreen.addCreateAccountButtonActionListener(l);
    }

    public void addLogoutButtonActionListener(ActionListener l) {
        logoutButton.addActionListener(l);
    }
}
