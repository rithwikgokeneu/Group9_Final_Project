package com.blooddonation.ui.panels;

import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//Volunteer created

public class VolunteerPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public VolunteerPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("👥 Volunteer Organization Dashboard 👥");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(0, 150, 100));
        
        JButton assignBtn = new JButton("➕ Assign New Volunteer");
        assignBtn.setBackground(new Color(0, 150, 100));
        assignBtn.setForeground(Color.WHITE);
        assignBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        assignBtn.addActionListener(e -> showAssignDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(assignBtn, BorderLayout.EAST);

        //Volunteer  Visual Dashboard Created 
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> volunteerStats = new HashMap<>();
        volunteerStats.put("Active", 85);
        volunteerStats.put("Inactive", 20);
        volunteerStats.put("New", 15);
        volunteerStats.put("On Leave", 4);
        
        Map<String, Integer> driveStatus = new HashMap<>();
        driveStatus.put("Scheduled", 5);
        driveStatus.put("In Progress", 2);
        driveStatus.put("Completed", 18);
        
        dashboardPanel.add(new SimpleBarChart("👥 Volunteer Status", volunteerStats));
        updateCharts();

        // Stats
        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 0));
        stats.setOpaque(false);
        stats.add(createCard("👥 Active Volunteers", "124", new Color(200, 255, 200)));
        stats.add(createCard("📅 Upcoming Events", "3", new Color(255, 240, 200)));
        stats.add(createCard("⏱️ Total Hours", "1,050", new Color(200, 230, 255)));

        // Table with BETTER TEXT VISIBILITY
        String[] cols = {"Event Name", "Date", "Location", "Volunteers", "Status"};
        Object[][] data = {
            {"City Hall Drive", "2025-12-10", "Downtown", "15", "Ready"},
            {"Campus Awareness", "2025-12-12", "University", "8", "Recruiting"},
            {"Mall Donation Camp", "2025-12-18", "West Mall", "20", "Planning"}
        };
        
        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(0, 150, 100));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("📋 Event Assignments"));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(stats, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);
        center.add(topPanel, BorderLayout.NORTH);
        center.add(dashboardPanel, BorderLayout.CENTER);
        center.add(scroll, BorderLayout.SOUTH);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

    private JPanel createCard(String title, String val, Color bg) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(bg);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Dialog", Font.BOLD, 13));
        t.setForeground(new Color(40, 40, 40));
        JLabel v = new JLabel(val);
        v.setFont(new Font("Dialog", Font.BOLD, 24));
        v.setForeground(new Color(0, 120, 80));
        p.add(t, BorderLayout.NORTH);
        p.add(v, BorderLayout.CENTER);
        return p;
    }

    private void showAssignDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Assign Volunteer", true);
        dialog.setSize(350, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JTextField nameField = new JTextField();
        JComboBox<String> eventBox = new JComboBox<>(new String[]{"City Hall Drive", "Campus Awareness", "Mall Donation Camp"});
        JButton assignBtn = new JButton("✅ Assign");
        assignBtn.setBackground(new Color(0, 150, 100));
        assignBtn.setForeground(Color.WHITE);

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Select Event:"));
        dialog.add(eventBox);
        dialog.add(new JLabel(""));
        dialog.add(assignBtn);

        assignBtn.addActionListener(e -> {
            if(nameField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter a name.");
                return;
            }
            JOptionPane.showMessageDialog(dialog, "✅ Assigned to " + eventBox.getSelectedItem());
            dialog.dispose();
        });

        dialog.setVisible(true);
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
}
