package com.blooddonation.ui.panels;

import com.blooddonation.model.User;
import com.blooddonation.model.BloodUnit;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DriveSchedulingPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public DriveSchedulingPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("📅 Drive Scheduling Dashboard 📅");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(200, 0, 100));
        
        JButton scheduleBtn = new JButton("➕ Schedule New Drive");
        scheduleBtn.setBackground(new Color(200, 0, 100));
        scheduleBtn.setForeground(Color.WHITE);
        scheduleBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        scheduleBtn.addActionListener(e -> showScheduleDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(scheduleBtn, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> driveStatus = new HashMap<>();
        driveStatus.put("Confirmed", 5);
        driveStatus.put("Planning", 3);
        driveStatus.put("Pending", 2);
        driveStatus.put("Completed", 15);
        
        Map<String, Integer> donors = new HashMap<>();
        donors.put("Confirmed", 450);
        donors.put("Interested", 320);
        donors.put("Pending", 180);
        
        dashboardPanel.add(new SimpleBarChart("📊 Drive Status", driveStatus));
        updateCharts();

        // Calendar/List
        String[] cols = {"Date", "Location", "Organizer", "Target", "Status"};
        Object[][] data = {
            {"2025-12-10", "City Center", "Red Cross", "150", "Confirmed"},
            {"2025-12-15", "University", "Student Union", "300", "Planning"},
            {"2025-12-20", "Tech Park", "Corp CSR", "200", "Pending"}
        };
        
        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(200, 0, 100));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("📋 Upcoming Blood Drives"));

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

    private void showScheduleDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "📅 Schedule New Blood Drive", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JTextField locField = new JTextField();
        JTextField dateField = new JTextField("YYYY-MM-DD");
        JTextField orgField = new JTextField();
        JTextField targetField = new JTextField("100");
        JButton saveBtn = new JButton("✅ Schedule Drive");
        saveBtn.setBackground(new Color(0, 150, 100));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Dialog", Font.BOLD, 13));

        dialog.add(new JLabel("📍 Location:"));
        dialog.add(locField);
        dialog.add(new JLabel("📅 Date:"));
        dialog.add(dateField);
        dialog.add(new JLabel("👤 Organizer:"));
        dialog.add(orgField);
        dialog.add(new JLabel("🎯 Target:"));
        dialog.add(targetField);
        dialog.add(new JLabel(""));
        dialog.add(saveBtn);

        saveBtn.addActionListener(e -> {
            if(locField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Location is required.");
                return;
            }
            tableModel.addRow(new Object[]{dateField.getText(), locField.getText(), orgField.getText(), targetField.getText(), "Pending"});
            JOptionPane.showMessageDialog(dialog, "✅ Drive Scheduled Successfully!");
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void updateCharts() {
        if (dashboardPanel == null) return;
        if (dashboardPanel.getComponentCount() >= 2) {
            dashboardPanel.remove(1);
        }
        Map<String, Integer> invStats = new HashMap<>();
        for (BloodUnit u : DataStore.getInstance().getInventory()) {
            String key = u.getBloodType();
            invStats.put(key, invStats.getOrDefault(key, 0) + 1);
        }
        dashboardPanel.add(new SimpleBarChart("📦 Inventory by Blood Type", invStats));
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }
}
