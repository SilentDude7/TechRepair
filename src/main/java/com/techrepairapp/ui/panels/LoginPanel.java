package com.techrepairapp.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;
    private boolean authenticated = false;

    public LoginPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        // Username Label and Field
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        add(usernameField, gbc);

        // Password Label and Field
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        add(passwordField, gbc);

        // Login Button
        gbc.gridx = 1;
        gbc.gridy = 2;
        loginButton = new JButton("Login");
        add(loginButton, gbc);

        // Message Label
        gbc.gridy = 3;
        messageLabel = new JLabel();
        add(messageLabel, gbc);

        // Add Action Listener to Login Button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Example check
        if ("admin".equals(username) && "password".equals(password)) {
            authenticated = true;
            messageLabel.setText("Login successful");
            messageLabel.setForeground(Color.GREEN);
        } else {
            authenticated = false;
            messageLabel.setText("Invalid credentials");
            messageLabel.setForeground(Color.RED);
        }
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public JButton getLoginButton() {
        return loginButton;
    }
}
