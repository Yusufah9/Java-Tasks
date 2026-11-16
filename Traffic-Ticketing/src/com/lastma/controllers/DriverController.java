package com.lastma.controllers;

import com.lastma.data.models.Driver;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.dtos.responses.RegisterDriverResponse;
import com.lastma.services.DriverService;
import com.lastma.services.DriverServiceImpl;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class DriverController {
    private DriverService driverService = new DriverServiceImpl();

    public DriverController() {
    }

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    public RegisterDriverResponse registerDriver(RegisterDriverRequest request) {
        if (request == null) {
            RegisterDriverResponse response = new RegisterDriverResponse();
            response.setMessage("Failed: Request cannot be null");
            return response;
        }

        if (request.getLicenseNumber() == null || request.getLicenseNumber().trim().isEmpty()) {
            RegisterDriverResponse response = new RegisterDriverResponse();
            response.setMessage("Failed: License number is required");
            return response;
        }

        Driver driver = driverService.registerDriver(request);
        if (driver == null) {
            RegisterDriverResponse response = new RegisterDriverResponse();
            response.setLicenseNumber(request.getLicenseNumber());
            response.setMessage("Failed: Driver with license number " + request.getLicenseNumber() + " already exists or could not be saved");
            return response;
        }

        RegisterDriverResponse response = Mapper.map(driver);
        response.setMessage("Driver registered successfully");
        return response;
    }

    public Driver findById(int id) {
        return driverService.findById(id);
    }

    public Driver findDriverById(int id) {
        return driverService.findDriverById(id);
    }

    public Driver findByLicenseNumber(String licenseNumber) {
        return driverService.findByLicenseNumber(licenseNumber);
    }

    public Driver findDriverByLicenseNumber(String licenseNumber) {
        return driverService.findDriverByLicenseNumber(licenseNumber);
    }

    public ArrayList findAll() {
        return driverService.findAll();
    }

    public ArrayList findAllDrivers() {
        return driverService.findAllDrivers();
    }
}
