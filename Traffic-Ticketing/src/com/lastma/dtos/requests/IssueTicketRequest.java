package com.lastma.dtos.requests;

import com.lastma.data.models.ViolationType;

public class IssueTicketRequest {
    private int driverId;
    private int officerId;
    private String plateNumber;
    private ViolationType violationType;
    private double fineAmount;
    private String location;

    public IssueTicketRequest() {
    }

    public IssueTicketRequest(int driverId, int officerId, String plateNumber, ViolationType violationType, double fineAmount, String location) {
        this.driverId = driverId;
        this.officerId = officerId;
        this.plateNumber = plateNumber;
        this.violationType = violationType;
        this.fineAmount = fineAmount;
        this.location = location;
    }

    public IssueTicketRequest(int driverId, int officerId, String plateNumber, ViolationType violationType, String location) {
        this.driverId = driverId;
        this.officerId = officerId;
        this.plateNumber = plateNumber;
        this.violationType = violationType;
        if (violationType != null) {
            this.fineAmount = violationType.getDefaultFineAmount();
        }
        this.location = location;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public ViolationType getViolationType() {
        return violationType;
    }

    public void setViolationType(ViolationType violationType) {
        this.violationType = violationType;
        if (this.fineAmount == 0 && violationType != null) {
            this.fineAmount = violationType.getDefaultFineAmount();
        }
    }

    public void setViolationType(String violationType) {
        if (violationType != null) {
            this.violationType = ViolationType.valueOf(violationType.toUpperCase().trim());
            if (this.fineAmount == 0 && this.violationType != null) {
                this.fineAmount = this.violationType.getDefaultFineAmount();
            }
        }
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "IssueTicketRequest{" +
                "driverId=" + driverId +
                ", officerId=" + officerId +
                ", plateNumber='" + plateNumber + '\'' +
                ", violationType=" + violationType +
                ", fineAmount=" + fineAmount +
                ", location='" + location + '\'' +
                '}';
    }
}
