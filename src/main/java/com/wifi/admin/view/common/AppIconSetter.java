package com.wifi.admin.view.common;

import com.wifi.admin.exceptions.WiFiAppRuntimeException;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import java.io.IOException;

public class AppIconSetter {

    public static void setAppIconForJDialog(final JDialog guiDialog) {
        final ImageIcon icon = getAppIcon();
        if(icon != null) {
            guiDialog.setIconImage(icon.getImage());
        }
    }

    public static void setAppIconForJFrame(final JFrame guiFrame) {
        final ImageIcon icon = getAppIcon();
        if(icon != null) {
            guiFrame.setIconImage(icon.getImage());
        }
    }

    private static ImageIcon getAppIcon() {
        final Resource resource = new ClassPathResource("wifi_admin_app_icon.png");
        final ImageIcon icon;
        try {
            icon = new ImageIcon(resource.getContentAsByteArray(), "");
        } catch (IOException e) {
            throw new WiFiAppRuntimeException("Cannot set window app icon", e);
        }
        return icon;
    }
}
