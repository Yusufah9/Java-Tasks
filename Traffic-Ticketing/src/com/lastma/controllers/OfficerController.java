package com.lastma.controllers;

import com.lastma.data.models.Officer;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.dtos.responses.RegisterOfficerResponse;
import com.lastma.services.OfficerService;
import com.lastma.services.OfficerServiceImpl;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class OfficerController {
    private OfficerService officerService = new OfficerServiceImpl();

    public OfficerController() {
    }

    public OfficerController(OfficerService officerService) {
        this.officerService = officerService;
    }

    public RegisterOfficerResponse registerOfficer(RegisterOfficerRequest request) {
        if (request == null) {
            RegisterOfficerResponse response = new RegisterOfficerResponse();
            response.setMessage("Failed: Request cannot be null");
            return response;
        }

        if (request.getBadgeNumber() == null || request.getBadgeNumber().trim().isEmpty()) {
            RegisterOfficerResponse response = new RegisterOfficerResponse();
            response.setMessage("Failed: Badge number is required");
            return response;
        }

        Officer officer = officerService.registerOfficer(request);
        if (officer == null) {
            RegisterOfficerResponse response = new RegisterOfficerResponse();
            response.setBadgeNumber(request.getBadgeNumber());
            response.setMessage("Failed: Officer with badge number " + request.getBadgeNumber() + " already exists or could not be saved");
            return response;
        }

        RegisterOfficerResponse response = Mapper.map(officer);
        response.setMessage("Officer registered successfully");
        return response;
    }

    public Officer findById(int id) {
        return officerService.findById(id);
    }

    public Officer findOfficerById(int id) {
        return officerService.findOfficerById(id);
    }

    public Officer findByBadgeNumber(String badgeNumber) {
        return officerService.findByBadgeNumber(badgeNumber);
    }

    public Officer findOfficerByBadgeNumber(String badgeNumber) {
        return officerService.findOfficerByBadgeNumber(badgeNumber);
    }

    public ArrayList findAll() {
        return officerService.findAll();
    }

    public ArrayList findAllOfficers() {
        return officerService.findAllOfficers();
    }
}
