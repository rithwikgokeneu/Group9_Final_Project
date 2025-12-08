package com.blooddonation.ui;
//Main Frame Created
import com.blooddonation.model.User;
import com.blooddonation.ui.panels.*;
import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    
    private User currentUser;

    public MainFrame(User user) {
        this.currentUser = user;
        
        setTitle("LifeFlow - " + user.getRole().getDisplayName() + " Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout());

        // Top Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(245, 245, 245));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + user.getFullName());
        welcomeLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> logout());
        
        topBar.add(welcomeLabel, BorderLayout.WEST);
        topBar.add(logoutButton, BorderLayout.EAST);
        
        add(topBar, BorderLayout.NORTH);

        // Main Content Area - Select Panel based on Role
        JPanel contentPanel = getPanelForRole(user);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel getPanelForRole(User user) {
        switch (user.getRole()) {
            case DONOR:
                return new DonorDashboard(user);
            case HOSPITAL_COORDINATOR:
                return new HospitalDashboard(user);
            case BLOOD_BANK_STAFF:
                return new BankDashboard(user);
            case VOLUNTEER_ORGANIZER:
                return new VolunteerPanel(user);
            case TRANSPORT_STAFF:
                return new TransportPanel(user);
            case INVENTORY_MANAGER:
                return new InventoryManagerPanel(user);
            case ADMIN:
                return new AdminPanel(user);
            case HEALTH_DEPARTMENT_OFFICIAL:
                return new HealthOfficialPanel(user);
            case DRIVE_SCHEDULING_OFFICER:
                return new DriveSchedulingPanel(user);
            case SYSTEM_ADMINISTRATOR:
                return new SystemAdminPanel(user);
            case BLOOD_BANK_REGISTRATION_OFFICER:
                return new BankRegistrationPanel(user);
            case DONOR_INCENTIVES_COORDINATOR:
                return new IncentivesPanel(user);
            case PATIENT_COORDINATOR:
                return new PatientCoordinatorPanel(user);
            default:
                return new JPanel() {{
                    add(new JLabel("Dashboard for " + user.getRole() + " is under construction."));
                }};
        }
    }

    private void logout() {
        new LoginFrame().setVisible(true);
        this.dispose();
    }
}
