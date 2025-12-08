package com.blooddonation.ui.panels;

import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public AdminPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        JLabel title = new JLabel("Organization Administration");
        title.setFont(new Font("Dialog", Font.BOLD, 24));
        
        JButton createBtn = new JButton("Create New User");
        createBtn.setBackground(new Color(0, 123, 255));
        createBtn.setForeground(Color.WHITE);
        createBtn.addActionListener(e -> showCreateUserDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(createBtn, BorderLayout.EAST);
        
        // Visual Dashboard  Created 
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        dashboardPanel.setPreferredSize(new Dimension(0, 200));
        
        // Dummy Data for visuals since User objects are simple Created
        Map<String, Integer> userRoles = new HashMap<>();
        userRoles.put("Donors", 150);
        userRoles.put("Staff", 45);
        userRoles.put("Volunteers", 80);
        userRoles.put("Admins", 5);
        
        dashboardPanel.add(new SimpleBarChart("User Distribution", userRoles));
        updateCharts();

        // User Management Table Created
        String[] cols = {"User ID", "Full Name", "Role", "Email", "Status"};
        Object[][] data = {
            {"U-001", "John Doe", "Donor", "john@example.com", "Active"},
            {"U-002", "Dr. Sarah Smith", "Hospital Coord.", "sarah@hospital.com", "Active"},
            {"U-003", "Mike Bank", "Bank Staff", "mike@bloodbank.com", "Active"},
            {"U-004", "Tom Trucker", "Transport", "tom@transport.com", "On Leave"}
        };

        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("System Users"));

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

    private void updateCharts() {
        if (dashboardPanel == null) return;
        if (dashboardPanel.getComponentCount() >= 2) {
            dashboardPanel.remove(1);
        }
        Map<String, Integer> reqStats = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getUrgency();
            reqStats.put(key, reqStats.getOrDefault(key, 0) + 1);
        });
        dashboardPanel.add(new SimpleBarChart("🚨 Requests by Urgency", reqStats));
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }

    //Admin Create User Dialog

    private void showCreateUserDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Create New User", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"Donor", "Hospital Staff", "Bank Staff", "Volunteer", "Transport"});
        JButton createBtn = new JButton("Create User");

        dialog.add(new JLabel("Full Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Email:"));
        dialog.add(emailField);
        dialog.add(new JLabel("Role:"));
        dialog.add(roleBox);
        dialog.add(new JLabel(""));
        dialog.add(createBtn);

        createBtn.addActionListener(e -> {
            if(nameField.getText().isEmpty() || emailField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all fields.");
                return;
            }
            String id = "U-" + (1000 + (int)(Math.random() * 9000));
            tableModel.addRow(new Object[]{id, nameField.getText(), roleBox.getSelectedItem(), emailField.getText(), "Active"});
            JOptionPane.showMessageDialog(dialog, "User Created Successfully!\nID: " + id);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }
}
//AdminPanel