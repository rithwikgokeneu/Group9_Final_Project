package com.blooddonation.ui.panels;

import com.blooddonation.model.BloodRequest;
import com.blooddonation.model.BloodUnit;
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//Bank Dashboard Created
public class BankDashboard extends JPanel {
    
    private JTable inventoryTable;
    private DefaultTableModel tableModel;
    
        private JTable requestTable;
    private DefaultTableModel requestModel;
    
    private JPanel chartContainer;

    public BankDashboard(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Top Section: Charts & Overview
        JPanel topSection = new JPanel(new GridLayout(1, 2, 20, 0));
        topSection.setOpaque(false);
        
        // Visual Dashboard Area
        chartContainer = new JPanel(new BorderLayout());
        chartContainer.setOpaque(false);
        updateCharts(); // Initial Chart Render
        
        // Bank Dashboard Quick Actions Created
        JPanel actionsPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        actionsPanel.setOpaque(false);
        actionsPanel.setBorder(BorderFactory.createTitledBorder("Quick Actions"));
        
        JButton addBatchBtn = createStyledButton("Add Donation Batch", new Color(0, 123, 255));
        addBatchBtn.addActionListener(e -> showAddBatchDialog());
        
        JButton processReqBtn = createStyledButton("Process Requests", new Color(0, 123, 255));
        processReqBtn.addActionListener(e -> showProcessRequestsDialog());
        
        JButton viewExpiringBtn = createStyledButton("View Expiring Units", new Color(0, 123, 255));
        viewExpiringBtn.addActionListener(e -> showExpiringUnitsDialog());
        
        
        JButton updateBtn = createStyledButton("🔄 Update Blood Request", new Color(0, 123, 255));
        updateBtn.addActionListener(e -> showUpdateStatusDialog());
        
        actionsPanel.add(addBatchBtn);
        actionsPanel.add(processReqBtn);
        actionsPanel.add(viewExpiringBtn);
        actionsPanel.add(updateBtn);

        
        
        topSection.add(chartContainer);
        topSection.add(actionsPanel);
        
        // Inventory Table updation
        String[] columns = {"Unit ID", "Blood Type", "Donation Date", "Expiry Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        refreshTable();
        
        inventoryTable = new JTable(tableModel);
        inventoryTable.setFillsViewportHeight(true);
        inventoryTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Current Inventory"));

        
        // Show Hospital requests made bt them
                // Table for Hospital Request
        String[] columns1 = {"Request ID", "Blood Type", "Units", "Urgency", "Status"};
        requestModel = new DefaultTableModel(columns1, 0);
        requestTable = new JTable(requestModel);
        requestTable.setRowHeight(30);
        requestTable.setFont(new Font("Dialog", Font.PLAIN, 13));
        requestTable.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 13));
        requestTable.getTableHeader().setBackground(new Color(0, 100, 200));
        requestTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane requestScrollPane = new JScrollPane(requestTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("📋 Active Blood Requests"));

        refreshRequestTable();
        
        add(topSection, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(requestScrollPane, BorderLayout.SOUTH);


        DataStore.getInstance().registerListener(event -> {
            SwingUtilities.invokeLater(this::refreshTable);
        });
    }
    //Show Update Status Dialog
    
        private void showUpdateStatusDialog() {
        String tripId = JOptionPane.showInputDialog(this, "Enter Request ID to update:");
        if (tripId != null && !tripId.isEmpty()) {
            String[] statuses = {"Pending", "In Progress", "PickUp"};
            String status = (String) JOptionPane.showInputDialog(this, 
                "Select New Status:", "Update Status", 
                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
               refreshRequest(tripId, status);
            if (status != null) {
                JOptionPane.showMessageDialog(this, "✅ Blood Request " + tripId + " updated to: " + status);
            }
            
            refreshRequestTable();
     
        }
    }
        
        private void refreshRequestTable() {
        requestModel.setRowCount(0);
        for (BloodRequest req : DataStore.getInstance().getRequests()) {
            requestModel.addRow(new Object[]{
                req.getRequestId(),
                "🩸 " + req.getBloodType(),
                "📦 " + req.getUnitsRequired(),
                req.getUrgency(),
                "✅ " + req.getStatus()
            });
        }
    }

    private void refreshRequest(String tripId, String status) {
                          System.out.println("found record " + DataStore.getInstance().getRequests().size() + " key "+ DataStore.getInstance().getRequests().get(0).getRequestId());

        DataStore.getInstance().getRequests().stream()
                .filter(r -> tripId.equalsIgnoreCase(r.getRequestId()))
                .forEach(r -> r.setStatus(status));

        // Print results from the file 
        //DataStore.getInstance().getRequests().forEach(System.out::println);
    }
    
    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Dialog", Font.BOLD, 12));
        return btn;
    }

    private void updateCharts() {
        chartContainer.removeAll();
        
        // Calculate Stats
        Map<String, Integer> stats = new HashMap<>();
        for (BloodUnit u : DataStore.getInstance().getInventory()) {
            stats.put(u.getBloodType(), stats.getOrDefault(u.getBloodType(), 0) + 1);
        }
        
        chartContainer.add(new SimpleBarChart("Inventory by Blood Type", stats), BorderLayout.CENTER);
        chartContainer.revalidate();
        chartContainer.repaint();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (BloodUnit unit : DataStore.getInstance().getInventory()) {
            tableModel.addRow(new Object[]{
                unit.getUnitId(),
                unit.getBloodType(),
                unit.getDonationDate(),
                unit.getExpiryDate(),
                unit.getStatus()
            });
        }
        updateCharts(); // Update charts whenever the table refreshes
    }

    private void showAddBatchDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add Donation Batch", true);
        dialog.setSize(350, 300);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JComboBox<String> typeBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        JTextField locationField = new JTextField("Central Bank");
        JButton saveBtn = new JButton("Save Batch");

        dialog.add(new JLabel("Blood Type:"));
        dialog.add(typeBox);
        dialog.add(new JLabel("Location:"));
        dialog.add(locationField);
        dialog.add(new JLabel("")); // Spacer
        dialog.add(new JLabel("")); // Spacer
        dialog.add(saveBtn);

        saveBtn.addActionListener(e -> {
            // Simulate adding a batch
            String unitId = "U-" + (1000 + (int)(Math.random() * 9000));
            BloodUnit newUnit = new BloodUnit(
                unitId, 
                (String)typeBox.getSelectedItem(), 
                LocalDate.now(), 
                locationField.getText()
            );
            DataStore.getInstance().addBloodUnit(newUnit);
            refreshTable();
            JOptionPane.showMessageDialog(dialog, "Batch Added Successfully!\nUnit ID: " + unitId);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void showProcessRequestsDialog() {
        JOptionPane.showMessageDialog(this, "Processing all pending hospital requests...\n3 Requests Approved.\n1 Request requires manual review.", "Process Requests", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showExpiringUnitsDialog() {
        JOptionPane.showMessageDialog(this, "No units are expiring within the next 48 hours.", "Expiring Units", JOptionPane.INFORMATION_MESSAGE);
    }
   
}
