package com.lastma.dtos.responses;

public class RegisterOfficerResponse {
    private int id;
    private String name;
    private String badgeNumber;
    private String phoneNumber;
    private String email;
    private String message;

    public RegisterOfficerResponse() {
    }

    public RegisterOfficerResponse(int id, String name, String badgeNumber, String phoneNumber, String email, String message) {
        this.id = id;
        this.name = name;
        this.badgeNumber = badgeNumber;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.message = message;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "RegisterOfficerResponse{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", badgeNumber='" + badgeNumber + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
