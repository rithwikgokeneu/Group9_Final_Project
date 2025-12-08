package com.blooddonation.ui.panels;

import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//Patient Coordinator Panel Created

public class PatientCoordinatorPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public PatientCoordinatorPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("🩺 Patient Needs Coordination 🩺");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(150, 0, 150));
        header.add(title, BorderLayout.WEST);
        
        JButton matchBtn = new JButton("🔍 Find Donor Matches");
        matchBtn.setBackground(new Color(150, 0, 150));
        matchBtn.setForeground(Color.WHITE);
        matchBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        matchBtn.addActionListener(e -> showMatchDialog());
        header.add(matchBtn, BorderLayout.EAST);

        // Visual Dashboard creation
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        updateCharts();

        String[] cols = {"ID", "Patient", "Condition", "Required", "Urgency", "Status"};
        Object[][] data = {
            {"P-901", "Sarah Connor", "Surgery", "O-", "Critical", "Finding..."},
            {"P-902", "John Rambo", "Trauma", "AB+", "High", "Found!"},
            {"P-903", "Bruce Wayne", "Therapy", "A+", "Low", "Scheduled"}
        };

        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(150, 0, 150));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(table);

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

    private void showMatchDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "🔍 Find Match", true);
        dialog.setSize(350, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JTextField patientField = new JTextField();
        JComboBox<String> bloodBox = new JComboBox<>(new String[]{"O-", "A+", "AB+", "B-"});
        JButton searchBtn = new JButton("✅ Search");
        searchBtn.setBackground(new Color(0, 150, 100));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFont(new Font("Dialog", Font.BOLD, 13));

        dialog.add(new JLabel("👤 Patient:"));
        dialog.add(patientField);
        dialog.add(new JLabel("🩸 Type:"));
        dialog.add(bloodBox);
        dialog.add(new JLabel(""));
        dialog.add(searchBtn);

        searchBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(dialog, "✅ Match found!\nDonor: John Doe\n✉️ Alert sent!");
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void updateCharts() {
        if (dashboardPanel == null) return;
        dashboardPanel.removeAll();
        Map<String, Integer> bloodNeeds = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getBloodType();
            bloodNeeds.put(key, bloodNeeds.getOrDefault(key, 0) + 1);
        });
        dashboardPanel.add(new SimpleBarChart("🩸 Blood Type Needs", bloodNeeds));

        Map<String, Integer> urgency = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getUrgency();
            urgency.put(key, urgency.getOrDefault(key, 0) + 1);
        });
        dashboardPanel.add(new SimpleBarChart("⚠️ Urgency Levels", urgency));
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }
}
