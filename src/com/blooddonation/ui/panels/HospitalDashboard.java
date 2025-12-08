package com.blooddonation.ui.panels;

import com.blooddonation.model.BloodRequest;
import com.blooddonation.model.BloodUnit;
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//Hospital Dashboard Created

public class HospitalDashboard extends JPanel {
    
    private JTable requestTable;
    private DefaultTableModel tableModel;
    private DefaultTableModel inventoryModel;
    private JTable inventoryTable;
    private JPanel dashboardPanel;

    public HospitalDashboard(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header with Emoji
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("🏥 Hospital Blood Request Manager 🏥");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(0, 100, 200));
        header.add(title, BorderLayout.WEST);

        // Header Actions button created
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        headerPanel.setOpaque(false);
        JButton newRequestBtn = new JButton("➕ New Request");
        newRequestBtn.setBackground(new Color(220, 20, 60));
        newRequestBtn.setForeground(Color.WHITE);
        newRequestBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        newRequestBtn.addActionListener(e -> showRequestDialog());
        headerPanel.add(newRequestBtn);
        
        // Hospital Visual Dashboard created
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        updateCharts();

        // Table with BETTER READABILITY
        String[] columns = {"Request ID", "Blood Type", "Units", "Urgency", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        requestTable = new JTable(tableModel);
        requestTable.setRowHeight(30);
        requestTable.setFont(new Font("Dialog", Font.PLAIN, 13));
        requestTable.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 13));
        requestTable.getTableHeader().setBackground(new Color(0, 100, 200));
        requestTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(requestTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("📋 Active Blood Requests"));

        refreshTable();

        inventoryModel = new DefaultTableModel(
    new String[] {"Unit ID", "Blood Type", "Donation Date", "Expiry Date", "Status"}, 0
);
inventoryModel.addRow(new Object[] {"D001", "Alice", "O+"});

inventoryTable = new JTable(inventoryModel);
JScrollPane donorScroll = new JScrollPane(inventoryTable);
donorScroll.setBorder(BorderFactory.createTitledBorder("Current Inventory"));
refresInvntoryTable();

//        tableModel.addRow(new Object[] {"Unit ID", "Blood Type", "Donation Date", "Expiry Date", "Status"});
//refresInvntoryTable();
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(headerPanel, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(topPanel, BorderLayout.NORTH);
        center.add(dashboardPanel, BorderLayout.CENTER);
        center.add(scrollPane, BorderLayout.SOUTH);
        center.add(donorScroll, BorderLayout.EAST);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> {
            SwingUtilities.invokeLater(() -> {
                refreshTable();
                updateCharts();
                refresInvntoryTable();
            });
        });
    }

    
        private void refresInvntoryTable() {
        inventoryModel.setRowCount(0);
        for (BloodUnit unit : DataStore.getInstance().getInventory()) {
            inventoryModel.addRow(new Object[]{
                unit.getUnitId(),
                unit.getBloodType(),
                unit.getDonationDate(),
                unit.getExpiryDate(),
                unit.getStatus()
            });
        }
    }
        
        
        
    private void showRequestDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "🏥 New Blood Request", true);
        dialog.setSize(300, 280);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JComboBox<String> typeBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        JSpinner unitSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JComboBox<String> urgencyBox = new JComboBox<>(new String[]{"🟢 Low", "🟡 Medium", "🔴 High", "⚠️ Critical"});
        JButton submitBtn = new JButton("📤 Submit Request");
        submitBtn.setBackground(new Color(220, 20, 60));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Dialog", Font.BOLD, 12));

        dialog.add(new JLabel("🩸 Blood Type:"));
        dialog.add(typeBox);
        dialog.add(new JLabel("📊 Units:"));
        dialog.add(unitSpinner);
        dialog.add(new JLabel("🚨 Urgency:"));
        dialog.add(urgencyBox);
        dialog.add(new JLabel("")); 
        dialog.add(submitBtn);

        submitBtn.addActionListener(e -> {
            DataStore.getInstance().addRequest(new BloodRequest(
                "REQ-" + System.currentTimeMillis(),
                "My Hospital",
                (String) typeBox.getSelectedItem(),
                (Integer) unitSpinner.getValue(),
                ((String) urgencyBox.getSelectedItem()).substring(2).trim()
            ));
            refreshTable();
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (BloodRequest req : DataStore.getInstance().getRequests()) {
            tableModel.addRow(new Object[]{
                req.getRequestId(),
                "🩸 " + req.getBloodType(),
                "📦 " + req.getUnitsRequired(),
                req.getUrgency(),
                "✅ " + req.getStatus()
            });
        }
    }

    private void updateCharts() {
        dashboardPanel.removeAll();
        Map<String, Integer> urgencyStats = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getUrgency();
            urgencyStats.put(key, urgencyStats.getOrDefault(key, 0) + 1);
        });
        dashboardPanel.add(new SimpleBarChart("🚨 Request Urgency Levels", urgencyStats));

        Map<String, Integer> demandStats = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getBloodType();
            demandStats.put(key, demandStats.getOrDefault(key, 0) + 1);
        });
        dashboardPanel.add(new SimpleBarChart("🩸 Blood Type Demand", demandStats));
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }
}
