package com.lastma.controllers;

import com.lastma.data.models.Ticket;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.PayTicketRequest;
import com.lastma.dtos.responses.IssueTicketResponse;
import com.lastma.dtos.responses.PayTicketResponse;
import com.lastma.dtos.responses.TicketResponse;
import com.lastma.services.TicketService;
import com.lastma.services.TicketServiceImpl;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

public class TicketController {
    private TicketService ticketService = new TicketServiceImpl();

    public TicketController() {
    }

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public IssueTicketResponse issueTicket(IssueTicketRequest request) {
        if (request == null) {
            IssueTicketResponse response = new IssueTicketResponse();
            response.setMessage("Failed: Request cannot be null");
            return response;
        }

        if (request.getPlateNumber() == null || request.getPlateNumber().trim().isEmpty()) {
            IssueTicketResponse response = new IssueTicketResponse();
            response.setMessage("Failed: Plate number is required");
            return response;
        }

        if (request.getViolationType() == null) {
            IssueTicketResponse response = new IssueTicketResponse();
            response.setMessage("Failed: Violation type is required");
            return response;
        }

        Ticket ticket = ticketService.issueTicket(request);
        if (ticket == null) {
            IssueTicketResponse response = new IssueTicketResponse();
            response.setMessage("Failed: Unable to issue ticket");
            return response;
        }

        return Mapper.mapToIssueTicketResponse(ticket, "Ticket issued successfully");
    }

    public PayTicketResponse payTicket(PayTicketRequest request) {
        if (request == null) {
            PayTicketResponse response = new PayTicketResponse();
            response.setMessage("Failed: Request cannot be null");
            return response;
        }

        if (request.getTicketId() <= 0) {
            PayTicketResponse response = new PayTicketResponse();
            response.setMessage("Failed: Invalid ticket ID");
            return response;
        }

        if (request.getAmount() <= 0) {
            PayTicketResponse response = new PayTicketResponse();
            response.setTicketId(request.getTicketId());
            response.setMessage("Failed: Payment amount must be greater than zero");
            return response;
        }

        Ticket ticket = ticketService.payTicket(request);
        if (ticket == null) {
            Ticket existingTicket = ticketService.findById(request.getTicketId());
            PayTicketResponse response = new PayTicketResponse();
            response.setTicketId(request.getTicketId());
            if (existingTicket == null) {
                response.setMessage("Failed: Ticket with ID " + request.getTicketId() + " not found");
            } else if (existingTicket.isPaid()) {
                response.setFineAmount(existingTicket.getFineAmount());
                response.setAmountPaid(existingTicket.getAmountPaid());
                response.setBalance(0.0);
                response.setPaid(true);
                response.setMessage("Ticket has already been fully paid");
            } else {
                response.setMessage("Failed: Payment could not be processed");
            }
            return response;
        }

        return Mapper.mapToPayTicketResponse(ticket, ticket.isPaid() ? "Ticket fully paid successfully" : "Partial payment recorded successfully");
    }

    public PayTicketResponse payTicket(int ticketId, double amount) {
        return payTicket(new PayTicketRequest(ticketId, amount));
    }

    public TicketResponse viewTicket(int id) {
        Ticket ticket = ticketService.findById(id);
        if (ticket == null) {
            return null;
        }
        return Mapper.map(ticket);
    }

    public TicketResponse findTicketById(int id) {
        return viewTicket(id);
    }

    public ArrayList viewTicketsByDriverId(int driverId) {
        ArrayList tickets = ticketService.findByDriverId(driverId);
        ArrayList responses = new ArrayList();
        for (int count = 0; count < tickets.size(); count++) {
            Ticket ticket = (Ticket) tickets.get(count);
            responses.add(Mapper.map(ticket));
        }
        return responses;
    }

    public ArrayList findTicketsByDriverId(int driverId) {
        return viewTicketsByDriverId(driverId);
    }

    public ArrayList viewTicketsByPlateNumber(String plateNumber) {
        ArrayList tickets = ticketService.findByPlateNumber(plateNumber);
        ArrayList responses = new ArrayList();
        for (int count = 0; count < tickets.size(); count++) {
            Ticket ticket = (Ticket) tickets.get(count);
            responses.add(Mapper.map(ticket));
        }
        return responses;
    }

    public ArrayList findTicketsByPlateNumber(String plateNumber) {
        return viewTicketsByPlateNumber(plateNumber);
    }

    public ArrayList viewAllTickets() {
        ArrayList tickets = ticketService.findAll();
        ArrayList responses = new ArrayList();
        for (int count = 0; count < tickets.size(); count++) {
            Ticket ticket = (Ticket) tickets.get(count);
            responses.add(Mapper.map(ticket));
        }
        return responses;
    }

    public ArrayList findAll() {
        return viewAllTickets();
    }

    public ArrayList viewUnpaidTickets() {
        ArrayList tickets = ticketService.findUnpaidTickets();
        ArrayList responses = new ArrayList();
        for (int count = 0; count < tickets.size(); count++) {
            Ticket ticket = (Ticket) tickets.get(count);
            responses.add(Mapper.map(ticket));
        }
        return responses;
    }

    public ArrayList viewPaidTickets() {
        ArrayList tickets = ticketService.findPaidTickets();
        ArrayList responses = new ArrayList();
        for (int count = 0; count < tickets.size(); count++) {
            Ticket ticket = (Ticket) tickets.get(count);
            responses.add(Mapper.map(ticket));
        }
        return responses;
    }
}
