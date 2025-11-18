package com.wifi.admin.view;

import com.wifi.admin.exceptions.WiFiAppRuntimeException;
import com.wifi.admin.service.UserService;
import com.wifi.admin.view.common.AppIconSetter;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.io.IOException;

public class WiFiUserAdminMainFrame extends JFrame {

    public WiFiUserAdminMainFrame(UserService service) {
        AppIconSetter.setAppIconForJFrame(this);
        setTitle("WiFi-User Administration");
        setSize(600, 400);
        setLocationRelativeTo(null);

        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        file.add(exit);

        JMenu admin = new JMenu("Admin");
        JMenuItem users = new JMenuItem("Manage Users");
        users.addActionListener(e -> new UserManagementFrame(service).setVisible(true));
        admin.add(users);

        bar.add(file);
        bar.add(admin);

        setJMenuBar(bar);
    }
}
