package com.wifi.admin.view;


import com.wifi.admin.service.UserService;
import com.wifi.admin.view.common.AppIconSetter;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Frame;
import java.awt.GridLayout;


public class LoginDialog extends JDialog {

    private boolean authenticated = false;

    public LoginDialog(final Frame parent, final UserService service) {
        super(parent, "Login", true);

        JTextField user = new JTextField(15);
        JPasswordField pass = new JPasswordField(15);
        JButton login = new JButton("Login");

        AppIconSetter.setAppIconForJDialog(this);
        login.addActionListener(e -> {
            if (service.authenticate(user.getText(), new String(pass.getPassword()))) {
                authenticated = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials");
            }
        });

        setLayout(new GridLayout(3, 2, 5, 5));
        add(new JLabel("Username:"));
        add(user);
        add(new JLabel("Password:"));
        add(pass);
        add(new JLabel());
        add(login);

        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isAuthenticated() {
        return authenticated;
    }
}
