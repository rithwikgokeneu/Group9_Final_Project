package com.blooddonation.ui;

//Login Frame Created

import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class LoginFrame extends JFrame {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;

    public LoginFrame() {
        setTitle("LifeFlow - Secure Blood Donation Management");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Container with Two Columns
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(Color.WHITE);
        
        // LEFT SIDE - INFO PANEL (Colorful Background)
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                
                // Gradient background: Red to Pink
                GradientPaint gp = new GradientPaint(0, 0, new Color(220, 20, 60), 0, h, new Color(255, 105, 180));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
                
                // Decorative circles
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillOval(-50, -50, 300, 300);
                g2d.fillOval(w - 200, h - 200, 350, 350);
            }
        };
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(50, 40, 50, 40));
        
        // Left Panel Content
        JLabel heartEmoji = new JLabel("❤️");
        heartEmoji.setFont(new Font("Dialog Symbol", Font.PLAIN, 80));
        heartEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel appName = new JLabel("LifeFlow");
        appName.setFont(new Font("Dialog", Font.BOLD, 48));
        appName.setForeground(Color.WHITE);
        appName.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel tagline = new JLabel("Save Lives, Share Blood");
        tagline.setFont(new Font("Dialog", Font.ITALIC, 20));
        tagline.setForeground(new Color(255, 255, 200));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel separator = new JLabel("━━━━━━━━━━━━━━━━━━");
        separator.setForeground(new Color(255, 255, 255, 100));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        String infoText = "<html><center>" +
                "<font size='4' color='white'><b>🌍 Connect & Collaborate</b></font><br>" +
                "<font size='3' color='#FFFFE0'>Manage blood donation drives</font><br><br>" +
                "<font size='4' color='white'><b>📊 Real-Time Dashboard</b></font><br>" +
                "<font size='3' color='#FFFFE0'>Track inventory & requests</font><br><br>" +
                "<font size='4' color='white'><b>🔐 Secure & Trusted</b></font><br>" +
                "<font size='3' color='#FFFFE0'>Role-based access control</font><br><br>" +
                "<font size='4' color='white'><b>👥 14 Specialized Roles</b></font><br>" +
                "<font size='3' color='#FFFFE0'>Donors, Hospitals, Coordinators</font>" +
                "</center></html>";
        
        JLabel infoLabel = new JLabel(infoText);
        infoLabel.setFont(new Font("Dialog", Font.PLAIN, 13));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(heartEmoji);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(appName);
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(separator);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(infoLabel);
        leftPanel.add(Box.createVerticalGlue());
        
        // Footer text on left
        JLabel footerLeft = new JLabel("<html><center><font size='2' color='white'>Join thousands of life-savers<br>making a real difference today</font></center></html>");
        footerLeft.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(footerLeft);
        
        // RIGHT SIDE - LOGIN FORM PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(new EmptyBorder(60, 50, 60, 50));
        
        // Login Title
        JLabel loginTitle = new JLabel("🔐 Secure Login");
        loginTitle.setFont(new Font("Dialog", Font.BOLD, 32));
        loginTitle.setForeground(new Color(220, 20, 60));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel loginSubtitle = new JLabel("Access your LifeFlow account");
        loginSubtitle.setFont(new Font("Dialog", Font.PLAIN, 14));
        loginSubtitle.setForeground(new Color(108, 117, 125));
        loginSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Form Panel (Card Style with Shadow)
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(new Color(250, 250, 255));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 230), 2, true),
            new EmptyBorder(30, 25, 30, 25)
        ));
        formPanel.setMaximumSize(new Dimension(350, 320));
        
        // Username Field
        JLabel userLabel = new JLabel("👤 Username");
        userLabel.setFont(new Font("Dialog", Font.BOLD, 13));
        userLabel.setForeground(new Color(220, 20, 60));
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(300, 42));
        usernameField.setMaximumSize(new Dimension(300, 42));
        usernameField.setFont(new Font("Dialog", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 220), 1),
            new EmptyBorder(8, 12, 8, 12)
        ));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setBackground(Color.WHITE);
        
        // Password Field
        JLabel passLabel = new JLabel("🔑 Password");
        passLabel.setFont(new Font("Dialog", Font.BOLD, 13));
        passLabel.setForeground(new Color(220, 20, 60));
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(300, 42));
        passwordField.setMaximumSize(new Dimension(300, 42));
        passwordField.setFont(new Font("Dialog", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 220), 1),
            new EmptyBorder(8, 12, 8, 12)
        ));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setBackground(Color.WHITE);
        
        // Login Button - Styled
        loginButton = new JButton("🚀 Sign In");
        loginButton.setPreferredSize(new Dimension(300, 48));
        loginButton.setMaximumSize(new Dimension(300, 48));
        loginButton.setBackground(new Color(220, 20, 60));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Dialog", Font.BOLD, 16));
        loginButton.setBorder(new EmptyBorder(0, 0, 0, 0));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Hover Effect
        loginButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                loginButton.setBackground(new Color(200, 10, 50));
                loginButton.setFont(new Font("Dialog", Font.BOLD, 17));
            }
            public void mouseExited(MouseEvent evt) {
                loginButton.setBackground(new Color(220, 20, 60));
                loginButton.setFont(new Font("Dialog", Font.BOLD, 16));
            }
        });
        
        loginButton.addActionListener(e -> {
            loginButton.setEnabled(false);
            loginButton.setText("⏳ Processing...");
            handleLogin(e);
        });
        
        messageLabel = new JLabel(" ");
        messageLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
        messageLabel.setForeground(new Color(220, 53, 69));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add to form panel
        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(6));
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(16));
        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(6));
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(28));
        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(messageLabel);
        
        // Help Text
        String helpText = "<html><center><br><font size='2' color='#6c757d'><b>Demo Credentials (All password: password):</b></font><br>" +
                         "<font size='2' color='#adb5bd'>" +
                         "👤 donor  •  🏥 hospital  •  🩸 bank  •  👥 volunteer<br>" +
                         "🚚 transport  •  📦 inventory  •  📅 drive  •  ⚙️ admin<br>" +
                         "🔧 sysadmin  •  🏛️ health  •  📋 reg  •  🎁 incentive  •  🩺 patient" +
                         "</font></center></html>";
        
        JLabel helpLabel = new JLabel(helpText);
        helpLabel.setFont(new Font("Dialog", Font.PLAIN, 10));
        helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        rightPanel.add(loginTitle);
        rightPanel.add(loginSubtitle);
        rightPanel.add(Box.createVerticalStrut(35));
        rightPanel.add(formPanel);
        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(helpLabel);
        
        // Add Left and Right panels to main container
        mainContainer.add(leftPanel, BorderLayout.WEST);
        mainContainer.add(rightPanel, BorderLayout.CENTER);
        
        add(mainContainer);
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        User user = DataStore.getInstance().authenticate(username, password);

        if (user != null) {
            // Open Main Dashboard
            MainFrame mainFrame = new MainFrame(user);
            mainFrame.setVisible(true);
            this.dispose(); // Close Login Frame
        } else {
            messageLabel.setText("❌ Invalid username or password.");
            loginButton.setEnabled(true);
            loginButton.setText("🚀 Sign In");
        }
    }
}
