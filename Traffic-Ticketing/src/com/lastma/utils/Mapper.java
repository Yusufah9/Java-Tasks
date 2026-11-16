package com.lastma.utils;

import com.lastma.data.models.Driver;
import com.lastma.data.models.Officer;
import com.lastma.data.models.Ticket;
import com.lastma.data.models.Vehicle;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.dtos.responses.IssueTicketResponse;
import com.lastma.dtos.responses.PayTicketResponse;
import com.lastma.dtos.responses.RegisterDriverResponse;
import com.lastma.dtos.responses.RegisterOfficerResponse;
import com.lastma.dtos.responses.RegisterVehicleResponse;
import com.lastma.dtos.responses.TicketResponse;

public class Mapper {

    public static Vehicle map(RegisterVehicleRequest request) {
        if (request == null) {
            return null;
 
        }
        Vehicle vehicle = new Vehicle();
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setMake(request.getMake());
        vehicle.setModel(request.getModel());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setDriverId(request.getDriverId());
        return vehicle;
    }

    public static Vehicle mapToVehicle(RegisterVehicleRequest request) {
        return map(request);
    }

    public static Vehicle toVehicle(RegisterVehicleRequest request) {
        return map(request);
    }

    public static void map(RegisterVehicleRequest request, Vehicle vehicle) {
        if (request == null || vehicle == null) {
            return;
        }
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setMake(request.getMake());
        vehicle.setModel(request.getModel());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setDriverId(request.getDriverId());
    }

    public static RegisterVehicleResponse map(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }
        RegisterVehicleResponse response = new RegisterVehicleResponse();
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setMake(vehicle.getMake());
        response.setModel(vehicle.getModel());
        response.setColor(vehicle.getColor());
        response.setVehicleType(vehicle.getVehicleType());
        response.setDriverId(vehicle.getDriverId());
        response.setMessage("Vehicle registered successfully");
        return response;
    }

    public static RegisterVehicleResponse mapToResponse(Vehicle vehicle) {
        return map(vehicle);
    }

    public static RegisterVehicleResponse toResponse(Vehicle vehicle) {
        return map(vehicle);
    }


    public static Driver map(RegisterDriverRequest request) {
        if (request == null) {
            return null;
        }
        Driver driver = new Driver();
        driver.setName(request.getName());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setEmail(request.getEmail());
        driver.setAddress(request.getAddress());
        return driver;
    }

    public static Driver mapToDriver(RegisterDriverRequest request) {
        return map(request);
    }

    public static Driver toDriver(RegisterDriverRequest request) {
        return map(request);
    }

    public static void map(RegisterDriverRequest request, Driver driver) {
        if (request == null || driver == null) {
            return;
        }
        driver.setName(request.getName());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setEmail(request.getEmail());
        driver.setAddress(request.getAddress());
    }

    public static RegisterDriverResponse map(Driver driver) {
        if (driver == null) {
            return null;
        }
        RegisterDriverResponse response = new RegisterDriverResponse();
        response.setId(driver.getId());
        response.setName(driver.getName());
        response.setLicenseNumber(driver.getLicenseNumber());
        response.setPhoneNumber(driver.getPhoneNumber());
        response.setEmail(driver.getEmail());
        response.setAddress(driver.getAddress());
        response.setMessage("Driver registered successfully");
        return response;
    }

    public static RegisterDriverResponse mapToResponse(Driver driver) {
        return map(driver);
    }

    public static RegisterDriverResponse toResponse(Driver driver) {
        return map(driver);
    }

 

    public static Officer map(RegisterOfficerRequest request) {
        if (request == null) {
            return null;
        }
        Officer officer = new Officer();
        officer.setName(request.getName());
        officer.setBadgeNumber(request.getBadgeNumber());
        officer.setPhoneNumber(request.getPhoneNumber());
        officer.setEmail(request.getEmail());
        return officer;
    }

    public static Officer mapToOfficer(RegisterOfficerRequest request) {
        return map(request);
    }

    public static Officer toOfficer(RegisterOfficerRequest request) {
        return map(request);
    }

    public static void map(RegisterOfficerRequest request, Officer officer) {
        if (request == null || officer == null) {
            return;
        }
        officer.setName(request.getName());
        officer.setBadgeNumber(request.getBadgeNumber());
        officer.setPhoneNumber(request.getPhoneNumber());
        officer.setEmail(request.getEmail());
    }

    public static RegisterOfficerResponse map(Officer officer) {
        if (officer == null) {
            return null;
        }
        RegisterOfficerResponse response = new RegisterOfficerResponse();
        response.setId(officer.getId());
        response.setName(officer.getName());
        response.setBadgeNumber(officer.getBadgeNumber());
        response.setPhoneNumber(officer.getPhoneNumber());
        response.setEmail(officer.getEmail());
        response.setMessage("Officer registered successfully");
        return response;
    }

    public static RegisterOfficerResponse mapToResponse(Officer officer) {
        return map(officer);
    }

    public static RegisterOfficerResponse toResponse(Officer officer) {
        return map(officer);
    }


    public static Ticket map(IssueTicketRequest request) {
        if (request == null) {
            return null;
        }
        Ticket ticket = new Ticket();
        ticket.setDriverId(request.getDriverId());
        ticket.setOfficerId(request.getOfficerId());
        ticket.setPlateNumber(request.getPlateNumber());
        ticket.setViolationType(request.getViolationType());
        ticket.setLocation(request.getLocation());

        if (request.getFineAmount() > 0) {
            ticket.setFineAmount(request.getFineAmount());
        } else if (request.getViolationType() != null) {
            ticket.setFineAmount(request.getViolationType().getDefaultFineAmount());
        }
        return ticket;
    }

    public static Ticket mapToTicket(IssueTicketRequest request) {
        return map(request);
    }

    public static Ticket toTicket(IssueTicketRequest request) {
        return map(request);
    }

    public static void map(IssueTicketRequest request, Ticket ticket) {
        if (request == null || ticket == null) {
            return;
        }
        ticket.setDriverId(request.getDriverId());
        ticket.setOfficerId(request.getOfficerId());
        ticket.setPlateNumber(request.getPlateNumber());
        ticket.setViolationType(request.getViolationType());
        ticket.setLocation(request.getLocation());
        if (request.getFineAmount() > 0) {
            ticket.setFineAmount(request.getFineAmount());
        } else if (request.getViolationType() != null) {
            ticket.setFineAmount(request.getViolationType().getDefaultFineAmount());
        }
    }

    public static TicketResponse map(Ticket ticket) {
        if (ticket == null) {
            return null;
        }
        TicketResponse response = new TicketResponse();
        response.setId(ticket.getId());
        response.setDriverId(ticket.getDriverId());
        response.setOfficerId(ticket.getOfficerId());
        response.setPlateNumber(ticket.getPlateNumber());
        response.setViolationType(ticket.getViolationType());
        response.setFineAmount(ticket.getFineAmount());
        response.setIssueDate(ticket.getIssueDate());
        response.setDueDate(ticket.getDueDate());
        response.setLocation(ticket.getLocation());
        response.setPaid(ticket.isPaid());
        response.setAmountPaid(ticket.getAmountPaid());
        return response;
    }

    public static TicketResponse mapToTicketResponse(Ticket ticket) {
        return map(ticket);
    }

    public static TicketResponse toTicketResponse(Ticket ticket) {
        return map(ticket);
    }

    public static IssueTicketResponse mapToIssueTicketResponse(Ticket ticket, String message) {
        if (ticket == null) {
            return null;
        }
        IssueTicketResponse response = new IssueTicketResponse();
        response.setId(ticket.getId());
        response.setDriverId(ticket.getDriverId());
        response.setOfficerId(ticket.getOfficerId());
        response.setPlateNumber(ticket.getPlateNumber());
        response.setViolationType(ticket.getViolationType());
        response.setFineAmount(ticket.getFineAmount());
        response.setIssueDate(ticket.getIssueDate());
        response.setDueDate(ticket.getDueDate());
        response.setLocation(ticket.getLocation());
        response.setPaid(ticket.isPaid());
        response.setAmountPaid(ticket.getAmountPaid());
        response.setMessage(message != null ? message : "Ticket issued successfully");
        return response;
    }

    public static PayTicketResponse mapToPayTicketResponse(Ticket ticket, String message) {
        if (ticket == null) {
            return null;
        }
        PayTicketResponse response = new PayTicketResponse();
        response.setTicketId(ticket.getId());
        response.setFineAmount(ticket.getFineAmount());
        response.setAmountPaid(ticket.getAmountPaid());
        double balance = ticket.getFineAmount() - ticket.getAmountPaid();
        response.setBalance(balance > 0 ? balance : 0.0);
        response.setPaid(ticket.isPaid());
        response.setMessage(message != null ? message : (ticket.isPaid() ? "Ticket fully paid" : "Partial payment received"));
        return response;
    }
}
