package com.lastma.dtos.requests;

import com.lastma.data.models.VehicleType;

public class RegisterVehicleRequest {
    private String plateNumber;
    private String make;
    private String model;
    private String color;
    private VehicleType vehicleType;
    private int driverId;

    public RegisterVehicleRequest() {
    }

    public RegisterVehicleRequest(String plateNumber, String make, String model, String color, VehicleType vehicleType, int driverId) {
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.color = color;
        this.vehicleType = vehicleType;
        this.driverId = driverId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        if (vehicleType != null) {
            this.vehicleType = VehicleType.valueOf(vehicleType.toUpperCase());
        }
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    @Override
    public String toString() {
        return "RegisterVehicleRequest{" +
                "plateNumber='" + plateNumber + '\'' +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", vehicleType=" + vehicleType +
                ", driverId=" + driverId +
                '}';
    }
}
