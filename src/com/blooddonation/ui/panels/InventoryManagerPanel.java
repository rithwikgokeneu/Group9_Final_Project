package com.blooddonation.ui.panels;
//Inventory Manager Panel
import com.blooddonation.model.BloodRequest;
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InventoryManagerPanel extends JPanel {
    
    private JPanel dashboardPanel;
    private JTable requestTable;
    private DefaultTableModel tableModel;
    public InventoryManagerPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("📦 Central Inventory Management 📦");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(0, 100, 200));
        
        JButton transferBtn = new JButton("🔄 Initiate Stock Transfer");
        transferBtn.setBackground(new Color(0, 120, 215));
        transferBtn.setForeground(Color.BLACK);
        transferBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        transferBtn.addActionListener(e -> showTransferDialog());
        
//        JButton updateBtn = new JButton("🔄 Update Blood Request");
//        updateBtn.setBackground(new Color(200, 150, 0));
//        updateBtn.setForeground(Color.BLACK);
//        updateBtn.setFont(new Font("Dialog", Font.BOLD, 12));
//        updateBtn.addActionListener(e -> showUpdateStatusDialog());
    
        // Create a panel to hold both buttons side by side
JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
buttonPanel.setOpaque(false); // keep background consistent

buttonPanel.add(transferBtn);
//buttonPanel.add(updateBtn);

        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> bloodTypes = new HashMap<>();
        bloodTypes.put("🔴 A+", 195);
        bloodTypes.put("🟠 B+", 135);
        bloodTypes.put("🔵 O+", 250);
        bloodTypes.put("🟡 AB+", 43);
        
        Map<String, Integer> locations = new HashMap<>();
        locations.put("Central", 250);
        locations.put("City", 150);
        locations.put("West", 100);
        
        Map<String, Integer> stockLevels = new HashMap<>();
        stockLevels.put("🟢 High", 150);
        stockLevels.put("🟡 Medium", 120);
        stockLevels.put("🔴 Low", 85);
        stockLevels.put("⚠️ Critical", 28);
        
        Map<String, Integer> shortages = new HashMap<>();
        shortages.put("O-", 28);
        shortages.put("AB-", 13);
        shortages.put("A-", 55);
        
        dashboardPanel.add(new SimpleBarChart("🩸 Blood Type Inventory", bloodTypes));
        dashboardPanel.add(new SimpleBarChart("🏢 Stock by Location", locations));
        dashboardPanel.add(new SimpleBarChart("📊 Stock Levels Status", stockLevels));
        dashboardPanel.add(new SimpleBarChart("⚠️ Critical Shortages", shortages));

        // Alerts - COLORFUL with CLEAR TEXT
        JPanel alerts = new JPanel(new FlowLayout(FlowLayout.LEFT));
        alerts.setBackground(new Color(255, 180, 180));
        alerts.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 0, 0), 3),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JLabel alertLabel = new JLabel("🚨 ALERT: O- and AB- levels are CRITICALLY LOW in West Wing Region!");
        alertLabel.setFont(new Font("Dialog", Font.BOLD, 14));
        alertLabel.setForeground(new Color(120, 0, 0));
        alerts.add(alertLabel);

        // Table for Hospital Request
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
        
        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(alerts, BorderLayout.NORTH);
        center.add(dashboardPanel, BorderLayout.CENTER);
        center.add(scrollPane, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);
    }

    private void showTransferDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "🔄 Transfer Stock", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JComboBox<String> sourceBox = new JComboBox<>(new String[]{"Central Bank", "City Branch", "West Wing"});
        JComboBox<String> destBox = new JComboBox<>(new String[]{"City Branch", "West Wing", "Central Bank"});
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"O-", "A+", "B+", "AB-"});
        JTextField unitsField = new JTextField();
        JButton sendBtn = new JButton("✅ Confirm Transfer");
        sendBtn.setBackground(new Color(0, 150, 100));
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setFont(new Font("Dialog", Font.BOLD, 12));

        dialog.add(new JLabel("📤 From:"));
        dialog.add(sourceBox);
        dialog.add(new JLabel("📥 To:"));
        dialog.add(destBox);
        dialog.add(new JLabel("🩸 Blood Type:"));
        dialog.add(typeBox);
        dialog.add(new JLabel("📦 Units:"));
        dialog.add(unitsField);
        dialog.add(new JLabel(""));
        dialog.add(sendBtn);

        sendBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(dialog, "✅ Transfer Created: " + unitsField.getText() + " units of " + typeBox.getSelectedItem());
            dialog.dispose();
        });

        dialog.setVisible(true);
        

    }
    
   
        private void showUpdateStatusDialog() {
        String tripId = JOptionPane.showInputDialog(this, "Enter Request ID to update:");
        if (tripId != null && !tripId.isEmpty()) {
            String[] statuses = {"Pending", "In Progress", "Completed"};
            String status = (String) JOptionPane.showInputDialog(this, 
                "Select New Status:", "Update Status", 
                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
               refreshRequest(tripId, status);
            if (status != null) {
                JOptionPane.showMessageDialog(this, "✅ Blood Request " + tripId + " updated to: " + status);
            }
            
            refreshTable();
     
        }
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

    private void refreshRequest(String tripId, String status) {
                          System.out.println("found record " + DataStore.getInstance().getRequests().size() + " key "+ DataStore.getInstance().getRequests().get(0).getRequestId());

        DataStore.getInstance().getRequests().stream()
                .filter(r -> tripId.equalsIgnoreCase(r.getRequestId()))
                .forEach(r -> r.setStatus(status));

        // Print results
        //DataStore.getInstance().getRequests().forEach(System.out::println);
    }
}
