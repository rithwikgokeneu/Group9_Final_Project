package com.blooddonation.model;
//Role Created
public enum Role {
    //Donor Created
    DONOR("Donor"),
    //Hospital Coordinator
    HOSPITAL_COORDINATOR("Hospital Coordinator"),
    BLOOD_BANK_STAFF("Blood Bank Staff"),
    VOLUNTEER_ORGANIZER("Volunteer Organizer"),
    TRANSPORT_STAFF("Transport Staff"),
    INVENTORY_MANAGER("Inventory Manager"),
    DRIVE_SCHEDULING_OFFICER("Drive Scheduling Officer"),
    ADMIN("Admin"),
    SYSTEM_ADMINISTRATOR("System Administrator"),
    HEALTH_DEPARTMENT_OFFICIAL("Health Department Official"),
    BLOOD_BANK_REGISTRATION_OFFICER("Blood Bank Registration Officer"),
    DONOR_INCENTIVES_COORDINATOR("Donor Incentives Coordinator"),
    PATIENT_COORDINATOR("Patient Coordinator");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
