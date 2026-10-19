package com.lastma.services;

import com.lastma.data.models.Driver;
import java.util.ArrayList;

public interface DriverService {
    Driver save(Driver driver);
    Driver registerDriver(Driver driver);
    Driver findById(int id);
    Driver findDriverById(int id);
    Driver findByLicenseNumber(String licenseNumber);
    Driver findDriverByLicenseNumber(String licenseNumber);
    ArrayList findAll();
    ArrayList findAllDrivers();
    public long count();
    public void deleteById(int id);
    public void delete(Driver driver);
    public void deleteAll();
    public boolean existsById(int id);
}
