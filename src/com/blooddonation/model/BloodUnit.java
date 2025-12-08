package com.blooddonation.model;
//Blood Unit Created

import java.time.LocalDate;

public class BloodUnit {
    private String unitId;
    private String bloodType; // A+, A-, B+, etc.
    private LocalDate donationDate;
    private LocalDate expiryDate;
    private String status; // "Available", "Reserved", "Expired", "Testing"
    private String location; // Blood Bank Name

    //Blood Unit class created

    public BloodUnit(String unitId, String bloodType, LocalDate donationDate, String location) {
        this.unitId = unitId;
        this.bloodType = bloodType;
        this.donationDate = donationDate;
        this.expiryDate = donationDate.plusDays(42); // Standard shelf life
        this.status = "Testing";
        this.location = location;
    }
   //Blood Unit Values Created
    public String getUnitId() { return unitId; }
    public String getBloodType() { return bloodType; }
    public LocalDate getDonationDate() { return donationDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getStatus() { return status; }
    public String getLocation() { return location; }

    public void setStatus(String status) { this.status = status; }
}
