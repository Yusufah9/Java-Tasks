package com.lastma.services;

import com.lastma.data.models.Officer;
import com.lastma.data.repositories.OfficerRepository;
import com.lastma.data.repositories.OfficerRepositoryImpl;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class OfficerServiceImpl implements OfficerService {
    private OfficerRepository officerRepository = new OfficerRepositoryImpl();

    public OfficerServiceImpl() {
    }

    public OfficerServiceImpl(OfficerRepository officerRepository) {
        this.officerRepository = officerRepository;
    }

    @Override
    public Officer save(Officer officer) {
        if (officer == null) {
            return null;
        }
        if (officer.getBadgeNumber() != null && officer.getId() == 0) {
            Officer existingOfficer = officerRepository.findByBadgeNumber(officer.getBadgeNumber());
            if (existingOfficer != null) {
                return null;
            }
        }
        return officerRepository.save(officer);
    }

    @Override
    public Officer registerOfficer(Officer officer) {
        return save(officer);
    }

    @Override
    public Officer registerOfficer(RegisterOfficerRequest request) {
        if (request == null) {
            return null;
        }
        Officer officer = Mapper.map(request);
        return save(officer);
    }

    @Override
    public Officer findById(int id) {
        return officerRepository.findById(id);
    }

    @Override
    public Officer findOfficerById(int id) {
        return findById(id);
    }

    @Override
    public Officer findByBadgeNumber(String badgeNumber) {
        if (badgeNumber == null) {
            return null;
        }
        return officerRepository.findByBadgeNumber(badgeNumber);
    }

    @Override
    public Officer findOfficerByBadgeNumber(String badgeNumber) {
        return findByBadgeNumber(badgeNumber);
    }

    @Override
    public ArrayList findAll() {
        return officerRepository.findAll();
    }

    @Override
    public ArrayList findAllOfficers() {
        return findAll();
    }

    @Override
    public long count() {
        return officerRepository.count();
    }

    @Override
    public void deleteById(int id) {
        officerRepository.deleteById(id);
    }

    @Override
    public void delete(Officer officer) {
        officerRepository.delete(officer);
    }

    @Override
    public void deleteAll() {
        officerRepository.deleteAll();
    }

    @Override
    public boolean existsById(int id) {
        return officerRepository.existsById(id);
    }
}
