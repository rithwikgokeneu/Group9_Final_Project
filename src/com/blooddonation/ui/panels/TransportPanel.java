package com.blooddonation.ui.panels;

import com.blooddonation.model.BloodRequest;
import com.blooddonation.model.User;
import com.blooddonation.model.BloodUnit;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.List;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TransportPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;
            private JTable requestTable;
    private DefaultTableModel requestModel;

    public TransportPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("🚚 Logistics & Transport Dashboard 🚚");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(150, 100, 0));
        
//        JButton updateBtn = new JButton("🔄 Update Delivery Status");
//        updateBtn.setBackground(new Color(200, 150, 0));
//        updateBtn.setForeground(Color.BLACK);
//        updateBtn.setFont(new Font("Dialog", Font.BOLD, 12));
//        updateBtn.addActionListener(e -> showUpdateStatusDialog());


        JButton updateBtn = new JButton("🔄 Update Request Status");
        updateBtn.setBackground(new Color(200, 150, 0));
        updateBtn.setForeground(Color.BLACK);
        updateBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        updateBtn.addActionListener(e -> showUpdateStatusDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(updateBtn, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> deliveryStatus = new HashMap<>();
        deliveryStatus.put("In Transit", 5);
        deliveryStatus.put("Delivered", 18);
        deliveryStatus.put("Pending", 3);
        deliveryStatus.put("Delayed", 1);
        
        Map<String, Integer> sourceDestination = new HashMap<>();
        sourceDestination.put("Central-Hosp", 8);
        sourceDestination.put("City-Hosp", 6);
        sourceDestination.put("West-Central", 5);
        sourceDestination.put("Other", 4);
        
        dashboardPanel.add(new SimpleBarChart("📊 Delivery Status", deliveryStatus));
        updateCharts();

        // Table with BETTER READABILITY
        String[] cols = {"Trip ID", "From", "To", "Cargo", "Driver", "ETA", "Status"};
        Object[][] data = {
            {"TRIP-881", "Central Bank", "General Hospital", "5 Units O-", "Tom", "10:30 AM", "In Transit"},
            {"TRIP-882", "City Branch", "Trauma Center", "10 Units AB+", "Sarah", "11:00 AM", "Scheduled"},
            {"TRIP-883", "West Wing", "Central Bank", "Expired Units", "Mike", "02:00 PM", "Pending"}
        };

//        tableModel = new DefaultTableModel(data, cols);
//        JTable table = new JTable(tableModel);
//        table.setRowHeight(28);
//        table.setFont(new Font("Dialog", Font.PLAIN, 12));
//        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
//        table.getTableHeader().setBackground(new Color(150, 100, 0));
//        table.getTableHeader().setForeground(Color.WHITE);
//        JScrollPane scroll = new JScrollPane(table);
//        scroll.setBorder(BorderFactory.createTitledBorder("📋 Active Deliveries"));
        
        
         // Table for Hospital Request in Transport
        String[] columns = {"Request ID", "Blood Type", "Units", "Urgency", "Status"};
        requestModel = new DefaultTableModel(columns, 0);
        requestTable = new JTable(requestModel);
        requestTable.setRowHeight(30);
        requestTable.setFont(new Font("Dialog", Font.PLAIN, 13));
        requestTable.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 13));
        requestTable.getTableHeader().setBackground(new Color(0, 100, 200));
        requestTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane requestScrollPane = new JScrollPane(requestTable);
        requestScrollPane.setBorder(BorderFactory.createTitledBorder("📋 Active Blood Requests"));

        refreshRequest();

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
       // center.add(scroll, BorderLayout.CENTER);
         center.add(requestScrollPane, BorderLayout.SOUTH);
        

        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

//    private void showUpdateStatusDialog() {
//        String tripId = JOptionPane.showInputDialog(this, "Enter Trip ID to update:");
//        if (tripId != null && !tripId.isEmpty()) {
//            String[] statuses = {"In Transit", "Delivered", "Delayed", "Cancelled"};
//            String status = (String) JOptionPane.showInputDialog(this, 
//                "Select New Status:", "Update Status", 
//                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
//            
//            if (status != null) {
//                JOptionPane.showMessageDialog(this, "✅ Trip " + tripId + " updated to: " + status);
//            }
//        }
//    }
    //Show the Status Dialog
        private void showUpdateStatusDialog() {
        String tripId = JOptionPane.showInputDialog(this, "Enter Request ID to update:");
        if (tripId != null && !tripId.isEmpty()) {
            String[] statuses = {"In Transit", "Delivered", "Delayed", "Cancelled"};
            String status = (String) JOptionPane.showInputDialog(this, 
                "Select New Status:", "Update Status", 
                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
               refreshRequest(tripId, status);
            if (status != null) {
                JOptionPane.showMessageDialog(this, "✅ Blood Request " + tripId + " updated to: " + status);
            }
            
            refreshRequest();
     
        }
    }
        
            private void refreshRequest(String tripId, String status) {
                          System.out.println("found record " + DataStore.getInstance().getRequests().size() + " key "+ DataStore.getInstance().getRequests().get(0).getRequestId());

        DataStore.getInstance().getRequests().stream()
                .filter(r -> tripId.equalsIgnoreCase(r.getRequestId()))
                .forEach(r -> r.setStatus(status));

        // Print results
        //DataStore.getInstance().getRequests().forEach(System.out::println);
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
    
            private void refreshRequest() {
        requestModel.setRowCount(0);
        List<String> validStatuses = Arrays.asList("In Transit", "Delivered", "Delayed", "Cancelled", "PickUp");
        for (BloodRequest req : DataStore.getInstance().getRequests()) {
            if(validStatuses.stream().anyMatch(v -> v.equalsIgnoreCase(req.getStatus()))) {
            requestModel.addRow(new Object[]{
                req.getRequestId(),
                "🩸 " + req.getBloodType(),
                "📦 " + req.getUnitsRequired(),
                req.getUrgency(),
                "✅ " + req.getStatus()
            });
        }
        }
    }
}
