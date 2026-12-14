package Ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginScreen extends JPanel{
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;

    private JPanel formContainer;

    public LoginScreen() {
        formContainer = new JPanel();
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        loginButton = new JButton("Log In");
        createAccountButton = new JButton("Create Account");

        initUi();
    }

    public void initUi() {
        setLayout(new GridBagLayout());
        formContainer.setLayout(new GridLayout(0, 1, 5, 5));

        passwordField.setMaximumSize(new Dimension(200, 20));
        usernameField.setMaximumSize(new Dimension(200, 20));

        formContainer.add(new JLabel("Username:"));
        formContainer.add(usernameField);
        formContainer.add(new JLabel("Password:"));
        formContainer.add(passwordField);
        formContainer.add(loginButton);
        formContainer.add(createAccountButton);

        add(formContainer);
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
