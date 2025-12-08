package com.blooddonation.ui;
// starter helper 
import javax.swing.*;

/**
 * Startup Helper - Shows instructions when app starts
 */
public class StartupHelper {
    
    public static void showWelcomeMessage() {
        String message = "🎉 WELCOME TO LIFEFLOW - BLOOD DONATION SYSTEM 🎉\n\n" +
                        "You're ready to use Java Faker!\n\n" +
                        "HOW TO GET STARTED:\n" +
                        "1️⃣  Login: sysadmin / password\n" +
                        "2️⃣  Find: System Administrator Console\n" +
                        "3️⃣  Click: RED BUTTON 'Run Java Faker Simulation'\n" +
                        "4️⃣  Wait: Watch realistic data populate!\n\n" +
                        "RESULT:\n" +
                        "✅ 50 Blood Units\n" +
                        "✅ 20 Hospital Requests\n" +
                        "✅ 30 Donor Profiles with FAKER names\n\n" +
                        "Then explore all 14 dashboards!\n" +
                        "Username: donor, hospital, inventory, etc.\n" +
                        "Password: password (for all accounts)\n\n" +
                        "Enjoy! 🩸";
        
        // Show only once during development
        String key = "lifeflow_welcome_shown";
        if (System.getProperty(key) == null) {
            JOptionPane.showMessageDialog(null, message, 
                "✅ Ready to Use!", 
                JOptionPane.INFORMATION_MESSAGE);
            System.setProperty(key, "true");
        }
    }
}
