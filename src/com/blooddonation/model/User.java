//user class created //

package com.blooddonation.model;

public class User {
    private String id;
    private String username;
    private String password;
    private String fullName;
    private Role role;
    private String email;
    private String bloodType; // Only relevant for Donors

    public User(String id, String username, String password, String fullName, Role role, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.email = email;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public Role getRole() { return role; }
    public String getEmail() { return email; }
    public String getBloodType() { return bloodType; }
    
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    
    public boolean validatePassword(String input) {
        return this.password.equals(input);
    }
}
