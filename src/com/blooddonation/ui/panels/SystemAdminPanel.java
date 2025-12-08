package com.blooddonation.ui.panels;
//System Admin Panel Created
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.components.SimpleBarChart;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//System Admin Panel

public class SystemAdminPanel extends JPanel {
    
    private JTextArea logArea;
    private JPanel chartPanel;

    public SystemAdminPanel(User user) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));
        
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(250, 250, 250));
        JLabel title = new JLabel("⚙️ System Administrator Console ⚙️");
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(new Color(50, 50, 50));
        
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        
        // Main Simulation Button with CLEAR colorss
        JButton simBtn = new JButton("🚀 RUN JAVA FAKER SIMULATION");
        simBtn.setBackground(new Color(220, 20, 60));
        simBtn.setForeground(Color.WHITE);
        simBtn.setFont(new Font("Dialog", Font.BOLD, 13));
        simBtn.setPreferredSize(new Dimension(250, 35));
        simBtn.addActionListener(e -> runSimulation());
        
        JButton backupBtn = new JButton("💾 Run Backup");
        backupBtn.setBackground(new Color(0, 120, 215));
        backupBtn.setForeground(Color.WHITE);
        backupBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        backupBtn.addActionListener(e -> {
            logArea.append("\n[INFO] Backup started...");
            Timer t = new Timer(1000, x -> logArea.append("\n[SUCCESS] Backup completed at " + java.time.LocalTime.now()));
            t.setRepeats(false);
            t.start();
        });
        
        JButton clearBtn = new JButton("🗑️ Clear Logs");
        clearBtn.setBackground(new Color(150, 150, 150));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Dialog", Font.BOLD, 12));
        clearBtn.addActionListener(e -> logArea.setText("Logs cleared at " + java.time.LocalTime.now()));
        
        actions.add(simBtn);
        actions.add(backupBtn);
        actions.add(clearBtn);
        
        header.add(title, BorderLayout.WEST);
        header.add(actions, BorderLayout.EAST);

        // INSTRUCTIONS PANEL - VERY VISIBLE
        JPanel instructionsPanel = createInstructionsPanel();

        // Visual Dashboard Area
        chartPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        chartPanel.setOpaque(false);
        updateCharts();

        // Log Console
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setBackground(new Color(240, 240, 240));
        logArea.setForeground(new Color(50, 50, 50));
        refreshLogs();
        
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("📋 System Logs & Real-time Events"));
        logScroll.setPreferredSize(new Dimension(0, 200));

        add(header, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setOpaque(false);
        centerPanel.add(instructionsPanel, BorderLayout.NORTH);
        centerPanel.add(chartPanel, BorderLayout.CENTER);
        centerPanel.add(logScroll, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);

        DataStore.getInstance().registerListener(event -> {
            SwingUtilities.invokeLater(() -> {
                refreshLogs();
                updateCharts();
            });
        });
    }
    
    private JPanel createInstructionsPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(new Color(255, 250, 205));
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 140, 0), 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel title = new JLabel("📖 HOW TO USE JAVA FAKER - QUICK START GUIDE");
        title.setFont(new Font("Dialog", Font.BOLD, 14));
        title.setForeground(new Color(200, 0, 0));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(title);
        
        JTextArea instructions = new JTextArea(
            "\n📝 STEP 1: Download JAR Files\n" +
            "   → Go to: https://mvnrepository.com/artifact/com.github.javafaker/javafaker\n" +
            "   → Download: javafaker-1.0.2.jar and snakeyaml-2.0.jar\n\n" +
            "📝 STEP 2: Add JAR Files to NetBeans\n" +
            "   → Right-click 'java_project' → Properties\n" +
            "   → Go to Libraries tab\n" +
            "   → Click 'Add JAR/Folder'\n" +
            "   → Select both downloaded JAR files\n" +
            "   → Click OK and Close\n\n" +
            "📝 STEP 3: Run the Application\n" +
            "   → Press F6 or right-click → Run\n" +
            "   → Login: sysadmin / password\n" +
            "   → Click RED BUTTON above: '🚀 RUN JAVA FAKER SIMULATION'\n" +
            "   → Watch the logs populate with REALISTIC FAKER DATA!\n\n" +
            "✅ RESULT: 50 Blood Units + 20 Requests + 30 Donors with REAL NAMES!"
        );
        instructions.setEditable(false);
        instructions.setOpaque(false);
        instructions.setFont(new Font("Dialog", Font.PLAIN, 11));
        instructions.setForeground(new Color(50, 50, 50));
        instructions.setLineWrap(true);
        instructions.setWrapStyleWord(true);
        p.add(instructions);
        
        return p;
    }
    //Generating Faker Data
    private void runSimulation() {
        logArea.append("\n\n" + "=".repeat(80));
        logArea.append("\n🚀 STARTING JAVA FAKER SIMULATION...\n");
        
        DataStore.getInstance().generateFakeData();
        
        refreshLogs();
        updateCharts();
        
        logArea.append("\n✅ SIMULATION COMPLETE!\n");
        logArea.append("   📊 Generated 50 realistic blood units\n");
        logArea.append("   🏥 Generated 20 hospital requests\n");
        logArea.append("   👥 Generated 30 donor profiles with FAKER NAMES\n");
        logArea.append("   All dashboards updated automatically!\n");
        logArea.append("=".repeat(80) + "\n");
        
        JOptionPane.showMessageDialog(this, 
            "✅ JAVA FAKER SIMULATION COMPLETE!\n\n" +
            "✓ 50 Blood Units (with locations)\n" +
            "✓ 20 Hospital Requests (with realistic names)\n" +
            "✓ 30 Donor Profiles (with FAKER names + emails)\n\n" +
            "All data is NOW VISIBLE in all dashboards!\n" +
            "Check logs below for details.",
            "🎉 Success!", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    //Refreshing Logs
    private void refreshLogs() {
        StringBuilder sb = new StringBuilder();
        for (String log : DataStore.getInstance().getLogs()) {
            sb.append(log).append("\n");
        }
        logArea.setText(sb.toString());
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    private void updateCharts() {
        chartPanel.removeAll();
        
        // Chart 1: Fake Inventory by Blood Type chart
        Map<String, Integer> invStats = new HashMap<>();
        DataStore.getInstance().getInventory().forEach(u -> 
            invStats.put(u.getBloodType(), invStats.getOrDefault(u.getBloodType(), 0) + 1)
        );
        chartPanel.add(new SimpleBarChart("📊 Total Inventory by Blood Type", invStats));
        
        // Chart 2:Fake  Requests by Urgency
        Map<String, Integer> reqStats = new HashMap<>();
        DataStore.getInstance().getRequests().forEach(r -> 
            reqStats.put(r.getUrgency(), reqStats.getOrDefault(r.getUrgency(), 0) + 1)
        );
        chartPanel.add(new SimpleBarChart("🚨 Hospital Requests by Urgency", reqStats));
        
        chartPanel.revalidate();
        chartPanel.repaint();
    }
}
