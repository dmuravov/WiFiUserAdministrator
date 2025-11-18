package com.wifi.admin;

import com.wifi.admin.service.UserService;
import com.wifi.admin.view.LoginDialog;
import com.wifi.admin.view.WiFiUserAdminMainFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

@SpringBootApplication
public class WiFiDesktopApplication {

    public static void main(String[] args) {

        var context = SpringApplication.run(WiFiDesktopApplication.class, args);

        SwingUtilities.invokeLater(() -> {
            UserService service = context.getBean(UserService.class);

            JFrame dummy = new JFrame(); // parent for dialog
            LoginDialog login = new LoginDialog(dummy, service);
            login.setVisible(true);

            if (!login.isAuthenticated()) System.exit(0);

            WiFiUserAdminMainFrame main = new WiFiUserAdminMainFrame(service);
            main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            main.setVisible(true);
        });
    }
}
