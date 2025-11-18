package com.wifi.admin.view;

import com.wifi.admin.model.User;
import com.wifi.admin.service.UserService;
import com.wifi.admin.view.common.AppIconSetter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserManagementFrame extends JFrame {

    private final UserService service;
    private final DefaultTableModel model;

    public UserManagementFrame(final UserService service) {
        this.service = service;

        AppIconSetter.setAppIconForJFrame(this);
        setTitle("User Management");
        setSize(500, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"ID", "Username"}, 0);
        JTable table = new JTable(model);

        refresh();

        JButton add = new JButton("Add");
        add.addActionListener(e -> createUser());

        JButton edit = new JButton("Edit");
        edit.addActionListener(e -> editUser(table));

        JButton del = new JButton("Delete");
        del.addActionListener(e -> deleteUser(table));

        JPanel panel = new JPanel();
        panel.add(add);
        panel.add(edit);
        panel.add(del);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);
    }

    private void refresh() {
        model.setRowCount(0);
        for (User u : service.listUsers()) {
            model.addRow(new Object[]{u.getId(), u.getUsername()});
        }
    }

    private void createUser() {
        String username = JOptionPane.showInputDialog(this, "Username:");
        if (username == null) return;

        String password = JOptionPane.showInputDialog(this, "Password:");
        if (password == null) return;

        service.createUser(username, password);
        refresh();
    }

    private void editUser(final JTable table) {
        int row = table.getSelectedRow();
        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);
        String username = JOptionPane.showInputDialog(this, "New username:");
        if (username == null) return;

        String password = JOptionPane.showInputDialog(this, "New password:");
        if (password == null) return;

        service.updateUser(id, username, password);
        refresh();
    }

    private void deleteUser(final JTable table) {
        int row = table.getSelectedRow();
        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);

        if (JOptionPane.showConfirmDialog(this, "Delete user?") == 0) {
            service.deleteUser(id);
            refresh();
        }
    }
}
