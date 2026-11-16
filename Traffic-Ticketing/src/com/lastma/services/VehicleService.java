package com.lastma.services;

import com.lastma.data.models.Vehicle;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import java.util.ArrayList;

public interface VehicleService {
    Vehicle save(Vehicle vehicle);
    Vehicle registerVehicle(Vehicle vehicle);
    Vehicle registerVehicle(RegisterVehicleRequest request);
    Vehicle findById(int id);
    Vehicle findVehicleById(int id);
    Vehicle findByPlateNumber(String plateNumber);
    Vehicle findVehicleByPlateNumber(String plateNumber);
    ArrayList findByDriverId(int driverId);
    ArrayList findVehiclesByDriverId(int driverId);
    ArrayList findAll();
    ArrayList findAllVehicles();
    public long count();
    public void deleteById(int id);
    public void delete(Vehicle vehicle);
    public void deleteAll();
    public boolean existsById(int id);
}
