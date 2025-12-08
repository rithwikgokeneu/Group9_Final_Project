package com.blooddonation.ui.panels;

import com.blooddonation.model.User;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HealthOfficialPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public HealthOfficialPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        JLabel title = new JLabel("Health Department Oversight");
        title.setFont(new Font("Dialog", Font.BOLD, 24));
        
        JButton reportBtn = new JButton("New Inspection Report");
        reportBtn.setBackground(new Color(220, 53, 69));
        reportBtn.setForeground(Color.WHITE);
        reportBtn.addActionListener(e -> showReportDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(reportBtn, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> ratings = new HashMap<>();
        ratings.put("A+", 8);
        ratings.put("A", 4);
        ratings.put("B", 2);
        ratings.put("C", 1);
        
        Map<String, Integer> auditTypes = new HashMap<>();
        auditTypes.put("Hygiene", 6);
        auditTypes.put("Storage", 4);
        auditTypes.put("Protocol", 3);
        auditTypes.put("Other", 2);
        
        dashboardPanel.add(new SimpleBarChart("Compliance Ratings", ratings));
        dashboardPanel.add(new SimpleBarChart("Audit Types", auditTypes));

        // Compliance Reports
        String[] cols = {"Report ID", "Entity", "Type", "Date", "Rating", "Action Required"};
        Object[][] data = {
            {"RPT-2025-001", "Central City Bank", "Hygiene Audit", "2025-11-01", "A+", "None"},
            {"RPT-2025-002", "Westside Plasma", "Storage Temp Check", "2025-11-15", "B-", "Calibrate Freezers"},
            {"RPT-2025-003", "City Hospital", "Transfusion Protocols", "2025-11-20", "A", "None"}
        };

        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Compliance & Audit Reports"));

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        
        add(center, BorderLayout.CENTER);
    }

    private void showReportDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "New Inspection Report", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField entityField = new JTextField();
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Hygiene Audit", "Storage Check", "Protocol Review"});
        JComboBox<String> ratingBox = new JComboBox<>(new String[]{"A+", "A", "B", "C", "F"});
        JTextField actionField = new JTextField("None");
        JButton saveBtn = new JButton("Submit Report");

        dialog.add(new JLabel("Entity Name:"));
        dialog.add(entityField);
        dialog.add(new JLabel("Audit Type:"));
        dialog.add(typeBox);
        dialog.add(new JLabel("Rating:"));
        dialog.add(ratingBox);
        dialog.add(new JLabel("Action Required:"));
        dialog.add(actionField);
        dialog.add(new JLabel(""));
        dialog.add(saveBtn);

        saveBtn.addActionListener(e -> {
            String id = "RPT-" + System.currentTimeMillis();
            tableModel.addRow(new Object[]{id, entityField.getText(), typeBox.getSelectedItem(), "2025-11-30", ratingBox.getSelectedItem(), actionField.getText()});
            dialog.dispose();
        });

        dialog.setVisible(true);
    }
}
