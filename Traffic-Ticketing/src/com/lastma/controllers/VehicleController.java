package com.lastma.controllers;

import com.lastma.data.models.Vehicle;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.dtos.responses.RegisterVehicleResponse;
import com.lastma.services.VehicleService;
import com.lastma.services.VehicleServiceImpl;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class VehicleController {
    private VehicleService vehicleService = new VehicleServiceImpl();

    public VehicleController() {
    }

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    public RegisterVehicleResponse registerVehicle(RegisterVehicleRequest request) {
        if (request == null) {
            RegisterVehicleResponse response = new RegisterVehicleResponse();
            response.setMessage("Failed: Request cannot be null");
            return response;
        }

        if (request.getPlateNumber() == null || request.getPlateNumber().trim().isEmpty()) {
            RegisterVehicleResponse response = new RegisterVehicleResponse();
            response.setMessage("Failed: Plate number is required");
            return response;
        }

        Vehicle vehicle = vehicleService.registerVehicle(request);
        if (vehicle == null) {
            RegisterVehicleResponse response = new RegisterVehicleResponse();
            response.setPlateNumber(request.getPlateNumber());
            response.setMessage("Failed: Vehicle with plate number " + request.getPlateNumber() + " already exists or could not be saved");
            return response;
        }

        RegisterVehicleResponse response = Mapper.map(vehicle);
        response.setMessage("Vehicle registered successfully");
        return response;
    }

    public Vehicle findById(int id) {
        return vehicleService.findById(id);
    }

    public Vehicle findVehicleById(int id) {
        return vehicleService.findVehicleById(id);
    }

    public Vehicle findByPlateNumber(String plateNumber) {
        return vehicleService.findByPlateNumber(plateNumber);
    }

    public Vehicle findVehicleByPlateNumber(String plateNumber) {
        return vehicleService.findVehicleByPlateNumber(plateNumber);
    }

    public ArrayList findByDriverId(int driverId) {
        return vehicleService.findByDriverId(driverId);
    }

    public ArrayList findVehiclesByDriverId(int driverId) {
        return vehicleService.findVehiclesByDriverId(driverId);
    }

    public ArrayList findAll() {
        return vehicleService.findAll();
    }

    public ArrayList findAllVehicles() {
        return vehicleService.findAllVehicles();
    }
}
