package com.lastma.services;

import com.lastma.data.models.Vehicle;
import com.lastma.data.repositories.VehicleRepository;
import com.lastma.data.repositories.VehicleRepositoryImpl;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class VehicleServiceImpl implements VehicleService {
    private VehicleRepository vehicleRepository = new VehicleRepositoryImpl();

    public VehicleServiceImpl() {
    }

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }
        if (vehicle.getPlateNumber() != null && vehicle.getId() == 0) {
            Vehicle existingVehicle = vehicleRepository.findByPlateNumber(vehicle.getPlateNumber());
            if (existingVehicle != null) {
                return null;
            }
        }
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle registerVehicle(Vehicle vehicle) {
        return save(vehicle);
    }

    @Override
    public Vehicle registerVehicle(RegisterVehicleRequest request) {
        if (request == null) {
            return null;
        }
        Vehicle vehicle = Mapper.map(request);
        return save(vehicle);
    }

    @Override
    public Vehicle findById(int id) {
        return vehicleRepository.findById(id);
    }

    @Override
    public Vehicle findVehicleById(int id) {
        return findById(id);
    }

    @Override
    public Vehicle findByPlateNumber(String plateNumber) {
        if (plateNumber == null) {
            return null;
        }
        return vehicleRepository.findByPlateNumber(plateNumber);
    }

    @Override
    public Vehicle findVehicleByPlateNumber(String plateNumber) {
        return findByPlateNumber(plateNumber);
    }

    @Override
    public ArrayList findByDriverId(int driverId) {
        return vehicleRepository.findByDriverId(driverId);
    }

    @Override
    public ArrayList findVehiclesByDriverId(int driverId) {
        return findByDriverId(driverId);
    }

    @Override
    public ArrayList findAll() {
        return vehicleRepository.findAll();
    }

    @Override
    public ArrayList findAllVehicles() {
        return findAll();
    }

    @Override
    public long count() {
        return vehicleRepository.count();
    }

    @Override
    public void deleteById(int id) {
        vehicleRepository.deleteById(id);
    }

    @Override
    public void delete(Vehicle vehicle) {
        vehicleRepository.delete(vehicle);
    }

    @Override
    public void deleteAll() {
        vehicleRepository.deleteAll();
    }

    @Override
    public boolean existsById(int id) {
        return vehicleRepository.existsById(id);
    }
}
