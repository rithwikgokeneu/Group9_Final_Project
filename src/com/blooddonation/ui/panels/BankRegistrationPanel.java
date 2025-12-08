package com.blooddonation.ui.panels;
//Bank Registration 
import com.blooddonation.model.User;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BankRegistrationPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public BankRegistrationPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("📋 Blood Bank Registration Portal 📋");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(0, 100, 200));
        
        JButton regBtn = new JButton("➕ Register New Bank");
        regBtn.setBackground(new Color(0, 150, 100));
        regBtn.setForeground(Color.WHITE);
        regBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        regBtn.addActionListener(e -> showRegistrationDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(regBtn, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> status = new HashMap<>();
        status.put("Active", 25);
        status.put("Under Review", 5);
        status.put("Pending", 3);
        status.put("Inactive", 2);
        
        Map<String, Integer> regions = new HashMap<>();
        regions.put("Downtown", 8);
        regions.put("North", 6);
        regions.put("South", 5);
        regions.put("East", 4);
        regions.put("West", 5);
        
        dashboardPanel.add(new SimpleBarChart("📊 Registration Status", status));
        dashboardPanel.add(new SimpleBarChart("🗺️ Banks by Region", regions));

        String[] cols = {"Bank ID", "Name", "License", "Region", "Status"};
        Object[][] data = {
            {"BB-001", "Central City Bank", "LIC-998877", "Downtown", "Active"},
            {"BB-002", "Westside Center", "LIC-554433", "West", "Review"},
            {"BB-003", "Emergency Unit", "LIC-112233", "North", "Active"}
        };

        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(0, 150, 100));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(table);
        
        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        
        add(center, BorderLayout.CENTER);
    }

    private void showRegistrationDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Register Bank", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JTextField nameField = new JTextField();
        JTextField licenseField = new JTextField();
        JTextField regionField = new JTextField();
        JButton saveBtn = new JButton("✅ Submit");
        saveBtn.setBackground(new Color(0, 150, 100));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Dialog", Font.BOLD, 13));

        dialog.add(new JLabel("🏥 Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("📜 License:"));
        dialog.add(licenseField);
        dialog.add(new JLabel("🗺️ Region:"));
        dialog.add(regionField);
        dialog.add(new JLabel(""));
        dialog.add(saveBtn);

        saveBtn.addActionListener(e -> {
            if(nameField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Name is required.");
                return;
            }
            String id = "BB-" + (100 + (int)(Math.random() * 900));
            tableModel.addRow(new Object[]{id, nameField.getText(), licenseField.getText(), regionField.getText(), "Review"});
            JOptionPane.showMessageDialog(dialog, "✅ Applied!\nTracking ID: " + id);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }
}
