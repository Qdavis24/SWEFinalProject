package Ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginScreen extends JPanel{
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;

    public LoginScreen() {
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        loginButton = new JButton("Log In");
        createAccountButton = new JButton("Create Account");

        initUi();
    }

    public void initUi() {
        setLayout(new GridLayout(0, 1, 5, 5));

        passwordField.setMaximumSize(new Dimension(300, 30));
        usernameField.setMaximumSize(new Dimension(300, 30));

        add(new JLabel("Username:"));
        add(usernameField);
        add(new JLabel("Password:"));
        add(passwordField);
        add(loginButton);
        add(createAccountButton);
    }


    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }

    public void addLoginButtonActionListener(ActionListener l) {
        loginButton.addActionListener(l);
    }

    public void addCreateAccountButtonActionListener(ActionListener l) {
        createAccountButton.addActionListener(l);
    }
}
