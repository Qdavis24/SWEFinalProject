package Ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainView extends JPanel{
    private JButton logoutButton;
    private JPanel placeholderPanel;
    public LoginScreen loginScreen;

    public MainView() {
        logoutButton = new JButton("Logout");
        placeholderPanel = new JPanel();
        loginScreen = new LoginScreen();
    }

    public void initUi() {
        setLayout(new BorderLayout());
        placeholderPanel.setLayout(new BorderLayout());
        add(logoutButton, BorderLayout.NORTH);
        add(placeholderPanel, BorderLayout.CENTER);
        switchPanel(loginScreen);
        toggleLogoutButton(false);
    }

    public void switchPanel(JPanel panel) {
        placeholderPanel.removeAll();
        placeholderPanel.add(panel, BorderLayout.CENTER);
        placeholderPanel.revalidate();
        placeholderPanel.repaint();
    }

    public void showError(String message) {

    }

    public void toggleLogoutButton(boolean on){
        logoutButton.setVisible(on);
    }

    public void addLoginButtonActionListener(ActionListener l) {
        loginScreen.addLoginButtonActionListener(l);
    }

    public void addCreateAccountButtonActionListener(ActionListener l) {
        loginScreen.addCreateAccountButtonActionListener(l);
    }

    public void addLogoutButtonActionListener(ActionListener l){
        logoutButton.addActionListener(l);
    }
}
