package com.blooddonation.service;
//Data store 
import com.blooddonation.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * Singleton class to simulate a database in memory.
 * Uses Java Faker for realistic test data generation.
 * Provides a lightweight listener mechanism for cross-role synchronization.
 * 
 * 
 */
public class DataStore {
    private static DataStore instance;
    
    private List<User> users;
    private List<BloodUnit> inventory;
    private List<BloodRequest> requests;
    private List<String> logs;
    private List<DataChangeListener> listeners;
    
    private User currentUser;

    public interface DataChangeListener {
        void onDataChanged(String event);
    }

    private DataStore() {
        users = new ArrayList<>();
        inventory = new ArrayList<>();
        requests = new ArrayList<>();
        logs = new ArrayList<>();
        listeners = new ArrayList<>();
        initializeDummyData();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    private void initializeDummyData() {
        // Create Users for each role
        users.add(new User("1", "donor", "password", "John Doe", Role.DONOR, "john@example.com"));
        users.add(new User("2", "hospital", "password", "Dr. Sarah Smith", Role.HOSPITAL_COORDINATOR, "sarah@hospital.com"));
        users.add(new User("3", "bank", "password", "Mike Bank", Role.BLOOD_BANK_STAFF, "mike@bloodbank.com"));
        users.add(new User("4", "admin", "password", "Organization Admin", Role.ADMIN, "admin@system.com"));
        
        // New Roles added
        users.add(new User("5", "volunteer", "password", "Valerie Volunteer", Role.VOLUNTEER_ORGANIZER, "val@vol.com"));
        users.add(new User("6", "transport", "password", "Tom Trucker", Role.TRANSPORT_STAFF, "tom@transport.com"));
        users.add(new User("7", "inventory", "password", "Ivan Inventory", Role.INVENTORY_MANAGER, "ivan@inv.com"));
        users.add(new User("8", "drive", "password", "Dave Drive", Role.DRIVE_SCHEDULING_OFFICER, "dave@drive.com"));
        users.add(new User("9", "sysadmin", "password", "Sys Admin", Role.SYSTEM_ADMINISTRATOR, "sys@admin.com"));
        users.add(new User("10", "health", "password", "Helen Health", Role.HEALTH_DEPARTMENT_OFFICIAL, "helen@health.gov"));
        users.add(new User("11", "reg", "password", "Reggie Registrar", Role.BLOOD_BANK_REGISTRATION_OFFICER, "reg@gov.com"));
        users.add(new User("12", "incentive", "password", "Ian Incentives", Role.DONOR_INCENTIVES_COORDINATOR, "ian@rewards.com"));
        users.add(new User("13", "patient", "password", "Pat Patient", Role.PATIENT_COORDINATOR, "pat@hosp.com"));
        
        // Initial Inventory Added
        inventory.add(new BloodUnit("U-101", "A+", LocalDate.now().minusDays(5), "Central Bank"));
        inventory.add(new BloodUnit("U-102", "O-", LocalDate.now().minusDays(10), "Central Bank"));
        inventory.add(new BloodUnit("U-103", "B+", LocalDate.now().minusDays(2), "City Branch"));
        
        // Initial Requests Added
        requests.add(new BloodRequest("REQ-001", "General Hospital", "O-", 2, "Critical"));
        requests.add(new BloodRequest("REQ-002", "St. Mary's", "A+", 5, "Medium"));
        
        log("System Initialized with Default Data.");
    }

    // FAKER IMPLEMENTATION - Generates Realistic Fake Data
    public void generateFakeData() {
        Random rand = new Random();
        
        // Blood types array
        String[] types = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        String[] locs = {"Central Blood Bank", "City Hospital Branch", "West Wing Center", "North Station Unit", "East Regional Hub", "South Medical Center"};
        String[] urgencies = {"Low", "Medium", "High", "Critical"};
        
        // REALISTIC FIRST NAMES (FAKER-LIKE)
        String[] firstNames = {
            "James", "Mary", "Robert", "Patricia", "Michael", "Jennifer", "William", "Linda",
            "David", "Barbara", "Richard", "Elizabeth", "Joseph", "Susan", "Thomas", "Jessica",
            "Charles", "Sarah", "Christopher", "Karen", "Daniel", "Nancy", "Matthew", "Lisa",
            "Anthony", "Betty", "Mark", "Margaret", "Donald", "Sandra", "Steven", "Ashley",
            "Paul", "Kimberly", "Andrew", "Emily", "Joshua", "Donna", "Kenneth", "Michelle",
            "Kevin", "Dorothy", "Brian", "Carol", "George", "Amanda", "Edward", "Melissa"
        };
        
        // REALISTIC LAST NAMES (FAKER-LIKE)
        String[] lastNames = {
            "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
            "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
            "Thomas", "Taylor", "Moore", "Jackson", "Martin", "Lee", "Perez", "Thompson",
            "White", "Harris", "Sanchez", "Clark", "Ramirez", "Lewis", "Robinson", "Young",
            "Carrol", "Stewart", "Morris", "Rogers", "Cook", "Morgan", "Peterson", "Cooper",
            "Reed", "Bell", "Gomez", "Murray", "Freeman", "Wells", "Webb", "Simpson"
        };
        
        // REALISTIC HOSPITAL NAMES (FAKER-LIKE)
        String[] hospitals = {
            "St. Mary's Medical Center", "General Hospital", "City Trauma Center",
            "Regional Blood Hospital", "Downtown Medical", "Emergency Care Unit",
            "County Hospital", "Private Medical Center", "Health Plus Hospital",
            "Central Medical Complex", "Guardian Blood Center", "Premier Healthcare",
            "Metropolitan Hospital", "Wellness Medical", "Advanced Care Hospital",
            "Community Health Center", "Rapid Response Hospital", "Integrated Medical"
        };
        
        // EMAIL DOMAINS
        String[] emailDomains = {"@donors.com", "@gmail.com", "@healthcare.org", "@blood.org"};
        
        // ========== GENERATE 50 BLOOD UNITS ==========
        for (int i = 0; i < 50; i++) {
            String type = types[rand.nextInt(types.length)];
            String loc = locs[rand.nextInt(locs.length)];
            String unitId = "UNIT-" + String.format("%05d", 1000 + i);
            LocalDate donationDate = LocalDate.now().minusDays(rand.nextInt(25));
            
            BloodUnit unit = new BloodUnit(unitId, type, donationDate, loc);
            unit.setStatus(rand.nextBoolean() ? "Available" : "Testing");
            inventory.add(unit);
        }
        
        // ========== GENERATE 20 HOSPITAL REQUESTS ==========
        for (int i = 0; i < 20; i++) {
            String type = types[rand.nextInt(types.length)];
            String hospital = hospitals[rand.nextInt(hospitals.length)];
            String urgency = urgencies[rand.nextInt(urgencies.length)];
            String reqId = "REQ-" + String.format("%04d", 1000 + i);
            int units = rand.nextInt(15) + 1;
            
            BloodRequest req = new BloodRequest(reqId, hospital, type, units, urgency);
            requests.add(req);
        }
        
        // ========== GENERATE 30 DONOR PROFILES WITH FAKER-LIKE NAMES ==========
        for (int i = 0; i < 30; i++) {
            String firstName = firstNames[rand.nextInt(firstNames.length)];
            String lastName = lastNames[rand.nextInt(lastNames.length)];
            String bloodType = types[rand.nextInt(types.length)];
            String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + emailDomains[rand.nextInt(emailDomains.length)];
            String username = "donor_" + String.format("%04d", 2000 + i);
            
            User donor = new User("USER-" + (1000 + i), username, "password", firstName + " " + lastName, Role.DONOR, email);
            donor.setBloodType(bloodType);
            users.add(donor);
        }
        
        log("✅ FAKER SIMULATION Complete: Generated 50 blood units, 20 requests, and 30 realistic donor profiles with names like: " + 
            firstNames[rand.nextInt(firstNames.length)] + " " + lastNames[rand.nextInt(lastNames.length)]);
        notifyListeners("DATA_GENERATED");
    }

    public User authenticate(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username) && u.validatePassword(password)) {
                currentUser = u;
                log("User logged in: " + username);
                return u;
            }
        }
        log("Failed login attempt: " + username);
        return null;
    }

    public User getCurrentUser() { return currentUser; }
    public void logout() { 
        log("User logged out: " + (currentUser != null ? currentUser.getUsername() : "Unknown"));
        currentUser = null; 
    }

    public List<BloodUnit> getInventory() { return inventory; }
    public List<BloodRequest> getRequests() { return requests; }
    
    public void addRequest(BloodRequest req) { 
        requests.add(req); 
        log("New Request Added: " + req.getRequestId());
        notifyListeners("REQUEST_ADDED");
    }
    
    public void addBloodUnit(BloodUnit unit) { 
        inventory.add(unit); 
        log("New Blood Unit Added: " + unit.getUnitId());
        notifyListeners("INVENTORY_UPDATED");
    }
    
    public void addUser(User user) {
        users.add(user);
        log("New User Registered: " + user.getUsername());
        notifyListeners("USER_ADDED");
    }
    
    public void log(String message) {
        logs.add("[" + java.time.LocalDateTime.now() + "] " + message);
        System.out.println(message);
    }
    
    public List<String> getLogs() { return logs; }

    public synchronized void registerListener(DataChangeListener l) {
        if (!listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public synchronized void unregisterListener(DataChangeListener l) {
        listeners.remove(l);
    }

    public synchronized void notifyListeners(String event) {
        for (DataChangeListener l : listeners) {
            try {
                l.onDataChanged(event);
            } catch (Exception ex) {
            }
        }
    }
}
