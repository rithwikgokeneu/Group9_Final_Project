package com.blooddonation.ui.panels;
//Incentive panel Created
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class IncentivesPanel extends JPanel {
    
    private DefaultTableModel tableModel;
    private JPanel dashboardPanel;

    public IncentivesPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("🎁 Donor Incentives & Rewards 🎁");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(255, 140, 0));
        
        JButton issueBtn = new JButton("🎯 Issue Reward");
        issueBtn.setBackground(new Color(255, 140, 0));
        issueBtn.setForeground(Color.WHITE);
        issueBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        issueBtn.addActionListener(e -> showIssueDialog());
        
        header.add(title, BorderLayout.WEST);
        header.add(issueBtn, BorderLayout.EAST);

        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> tiers = new HashMap<>();
        tiers.put("Bronze", 85);
        tiers.put("Silver", 35);
        tiers.put("Gold", 12);
        tiers.put("Platinum", 2);
        
        dashboardPanel.add(new SimpleBarChart("👑 Donor Tiers", tiers));
        updateCharts();

        // Tier Cards
        JPanel tiers_panel = new JPanel(new GridLayout(1, 3, 10, 0));
        tiers_panel.add(createTier("🥉 Bronze", "3 Donations", "Free Checkup"));
        tiers_panel.add(createTier("🥈 Silver", "10 Donations", "10% Discount"));
        tiers_panel.add(createTier("🥇 Gold", "25 Donations", "Priority Card"));

        // Recent Claims
        String[] cols = {"Donor", "Reward", "Date"};
        Object[][] data = {
            {"Alice Johnson", "Movie Voucher", "2025-11-28"},
            {"Bob Smith", "Health Checkup", "2025-11-29"}
        };
        
        tableModel = new DefaultTableModel(data, cols);
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(255, 140, 0));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("📋 Recent Claims"));

        add(header, BorderLayout.NORTH);
        
        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);
        center.add(dashboardPanel, BorderLayout.NORTH);
        center.add(tiers_panel, BorderLayout.CENTER);
        center.add(scroll, BorderLayout.SOUTH);
        
        add(center, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> SwingUtilities.invokeLater(this::updateCharts));
    }

    private JPanel createTier(String name, String criteria, String reward) {
        JPanel p = new JPanel(new GridLayout(3, 1));
        p.setBorder(BorderFactory.createLineBorder(new Color(200, 150, 0), 2));
        p.setBackground(new Color(255, 250, 200));
        JLabel n = new JLabel(name, SwingConstants.CENTER);
        n.setFont(new Font("Dialog", Font.BOLD, 14));
        n.setForeground(new Color(255, 100, 0));
        p.add(n);
        JLabel c = new JLabel(criteria, SwingConstants.CENTER);
        c.setFont(new Font("Dialog", Font.PLAIN, 11));
        c.setForeground(Color.DARK_GRAY);
        p.add(c);
        JLabel r = new JLabel(reward, SwingConstants.CENTER);
        r.setFont(new Font("Dialog", Font.BOLD, 11));
        r.setForeground(new Color(0, 100, 0));
        p.add(r);
        return p;
    }

    private void showIssueDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "🎁 Issue Reward", true);
        dialog.setSize(350, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JTextField nameField = new JTextField();
        JComboBox<String> rewardBox = new JComboBox<>(new String[]{"Movie Voucher", "Health Checkup", "Discount"});
        JButton issueBtn = new JButton("✅ Issue");
        issueBtn.setBackground(new Color(0, 150, 100));
        issueBtn.setForeground(Color.WHITE);
        issueBtn.setFont(new Font("Dialog", Font.BOLD, 13));

        dialog.add(new JLabel("👤 Donor:"));
        dialog.add(nameField);
        dialog.add(new JLabel("🎁 Reward:"));
        dialog.add(rewardBox);
        dialog.add(new JLabel(""));
        dialog.add(issueBtn);

        issueBtn.addActionListener(e -> {
            tableModel.addRow(new Object[]{nameField.getText(), rewardBox.getSelectedItem(), "2025-11-30"});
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
