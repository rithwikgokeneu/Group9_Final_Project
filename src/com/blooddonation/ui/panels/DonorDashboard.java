package com.blooddonation.ui.panels;
//Donor Panel Created
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class DonorDashboard extends JPanel {
    
    private JPanel dashboardPanel;
    
    public DonorDashboard(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // Header with Emoji
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel headerTitle = new JLabel("🩸 Donor Portal - Save Lives! 🩸");
        headerTitle.setFont(new Font("Dialog", Font.BOLD, 28));
        headerTitle.setForeground(new Color(180, 0, 40));
        header.add(headerTitle, BorderLayout.WEST);
        
        // Visual Dashboard
        dashboardPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        dashboardPanel.setOpaque(false);
        
        Map<String, Integer> donationTrends = new HashMap<>();
        donationTrends.put("Jan", 2);
        donationTrends.put("Feb", 1);
        donationTrends.put("Mar", 0);
        donationTrends.put("Apr", 1);
        
        dashboardPanel.add(new SimpleBarChart("📊 My Donations (Last 4 Months)", donationTrends));
        updateCharts();

        // Stats Panel - COLORFUL CARDS with BETTER TEXT CONTRAST
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        statsPanel.setOpaque(false);
        statsPanel.add(createStatCard("🔴 Blood Type", "O+", new Color(255, 200, 180)));
        statsPanel.add(createStatCard("❤️ Lives Saved", "12", new Color(180, 255, 180)));
        statsPanel.add(createStatCard("✅ Next Eligible", "Available Now", new Color(180, 220, 255)));

        // Actions Panel - COLORFUL BUTTONS WITH CLEAR TEXT
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setBorder(BorderFactory.createTitledBorder(null, "⚡ Quick Actions", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Dialog", Font.BOLD, 14)));
        actionPanel.setBackground(new Color(245, 245, 250));
        
        JButton scheduleBtn = new JButton("📅 Schedule Appointment");
        scheduleBtn.setBackground(new Color(70, 180, 255));
        scheduleBtn.setForeground(Color.WHITE);
        scheduleBtn.setFont(new Font("Dialog", Font.BOLD, 13));
        scheduleBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        scheduleBtn.addActionListener(e -> showScheduleDialog());
        
        JButton historyBtn = new JButton("📝 View Donation History");
        historyBtn.setBackground(new Color(70, 180, 100));
        historyBtn.setForeground(Color.WHITE);
        historyBtn.setFont(new Font("Dialog", Font.BOLD, 13));
        historyBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        historyBtn.addActionListener(e -> showHistoryDialog());
        
        actionPanel.add(Box.createVerticalStrut(10));
        actionPanel.add(scheduleBtn);
        actionPanel.add(Box.createVerticalStrut(10));
        actionPanel.add(historyBtn);

        JPanel topSection = new JPanel(new BorderLayout(0, 15));
        topSection.setOpaque(false);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(statsPanel, BorderLayout.CENTER);
        topSection.add(dashboardPanel, BorderLayout.SOUTH);
        
        add(topSection, BorderLayout.NORTH);
        add(actionPanel, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> {
            SwingUtilities.invokeLater(this::updateCharts);
        });
    }

    private JPanel createStatCard(String title, String value, Color bg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bg);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Dialog", Font.BOLD, 16));
        titleLbl.setForeground(new Color(40, 40, 40));
        
        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Dialog", Font.BOLD, 32));
        valueLbl.setForeground(new Color(180, 0, 40));
        
        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);
        return card;
    }

    private void showScheduleDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "📅 Schedule Donation", true);
        dialog.setSize(350, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);

        JComboBox<String> centerBox = new JComboBox<>(new String[]{"Central Blood Bank", "City Hospital", "Community Drive"});
        JTextField dateField = new JTextField("YYYY-MM-DD");
        JButton confirmBtn = new JButton("✅ Confirm Appointment");
        confirmBtn.setBackground(new Color(70, 180, 100));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFont(new Font("Dialog", Font.BOLD, 12));

        dialog.add(new JLabel("🏥 Select Center:"));
        dialog.add(centerBox);
        dialog.add(new JLabel("📅 Date:"));
        dialog.add(dateField);
        dialog.add(new JLabel(""));
        dialog.add(confirmBtn);

        confirmBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(dialog, "✅ Appointment Confirmed for " + dateField.getText());
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void showHistoryDialog() {
        String history = "🩸 Your Donation History:\n\n" +
                        "1. 2025-09-12: 🔴 Whole Blood (1 Unit)\n" +
                        "2. 2025-06-10: 🟡 Whole Blood (1 Unit)\n" +
                        "3. 2025-02-15: 🟢 Platelets";
        JOptionPane.showMessageDialog(this, history, "📝 My Donation History", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateCharts() {
        // Second chart shows real-time demand from DataStore
        Map<String, Integer> demand = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> {
            String key = r.getBloodType();
            demand.put(key, demand.getOrDefault(key, 0) + 1);
        });
        if (dashboardPanel.getComponentCount() >= 2) {
            dashboardPanel.remove(1);
        }
        dashboardPanel.add(new SimpleBarChart("🩸 Blood Types in Need", demand));
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }
}
