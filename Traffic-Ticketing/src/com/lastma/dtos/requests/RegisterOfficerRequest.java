package com.lastma.dtos.requests;

public class RegisterOfficerRequest {
    private String name;
    private String badgeNumber;
    private String phoneNumber;
    private String email;

    public RegisterOfficerRequest() {
    }

    public RegisterOfficerRequest(String name, String badgeNumber, String phoneNumber, String email) {
        this.name = name;
        this.badgeNumber = badgeNumber;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBadgeNumber() {
        return badgeNumber;
    }

    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "RegisterOfficerRequest{" +
                "name='" + name + '\'' +
                ", badgeNumber='" + badgeNumber + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
