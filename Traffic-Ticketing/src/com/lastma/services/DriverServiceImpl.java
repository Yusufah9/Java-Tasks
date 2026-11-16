package com.lastma.services;

import com.lastma.data.models.Driver;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.data.repositories.DriverRepositoryImpl;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class DriverServiceImpl implements DriverService {
    private DriverRepository driverRepository = new DriverRepositoryImpl();

    public DriverServiceImpl() {
    }

    public DriverServiceImpl(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public Driver save(Driver driver) {
        if (driver == null) {
            return null;
        }
        if (driver.getLicenseNumber() != null && driver.getId() == 0) {
            Driver existingDriver = driverRepository.findByLicenseNumber(driver.getLicenseNumber());
            if (existingDriver != null) {
                return null;
            }
        }
        return driverRepository.save(driver);
    }

    @Override
    public Driver registerDriver(Driver driver) {
        return save(driver);
    }

    @Override
    public Driver registerDriver(RegisterDriverRequest request) {
        if (request == null) {
            return null;
        }
        Driver driver = Mapper.map(request);
        return save(driver);
    }

    @Override
    public Driver findById(int id) {
        return driverRepository.findById(id);
    }

    @Override
    public Driver findDriverById(int id) {
        return findById(id);
    }

    @Override
    public Driver findByLicenseNumber(String licenseNumber) {
        if (licenseNumber == null) {
            return null;
        }
        return driverRepository.findByLicenseNumber(licenseNumber);
    }

    @Override
    public Driver findDriverByLicenseNumber(String licenseNumber) {
        return findByLicenseNumber(licenseNumber);
    }

    @Override
    public ArrayList findAll() {
        return driverRepository.findAll();
    }

    @Override
    public ArrayList findAllDrivers() {
        return findAll();
    }

    @Override
    public long count() {
        return driverRepository.count();
    }

    @Override
    public void deleteById(int id) {
        driverRepository.deleteById(id);
    }

    @Override
    public void delete(Driver driver) {
        driverRepository.delete(driver);
    }

    @Override
    public void deleteAll() {
        driverRepository.deleteAll();
    }

    @Override
    public boolean existsById(int id) {
        return driverRepository.existsById(id);
    }
}
