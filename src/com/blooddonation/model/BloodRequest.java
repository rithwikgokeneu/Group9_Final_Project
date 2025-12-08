package com.blooddonation.model;
//blood request file

import java.time.LocalDateTime;

public class BloodRequest {
    private String requestId;
    private String hospitalName;
    private String bloodType;
    private int unitsRequired;
    private String urgency; // "Critical", "High", "Medium", "Low"
    private String status; // "Pending", "Approved", "Dispatched", "Delivered"
    private LocalDateTime requestTime;

    public BloodRequest(String requestId, String hospitalName, String bloodType, int unitsRequired, String urgency) {
        this.requestId = requestId;
        this.hospitalName = hospitalName;
        this.bloodType = bloodType;
        this.unitsRequired = unitsRequired;
        this.urgency = urgency;
        this.status = "Pending";
        this.requestTime = LocalDateTime.now();
    }

    public String getRequestId() { return requestId; }
    public String getHospitalName() { return hospitalName; }
    public String getBloodType() { return bloodType; }
    public int getUnitsRequired() { return unitsRequired; }
    public String getUrgency() { return urgency; }
    public String getStatus() { return status; }
    public LocalDateTime getRequestTime() { return requestTime; }

    public void setStatus(String status) { this.status = status; }
}
//blood request file


