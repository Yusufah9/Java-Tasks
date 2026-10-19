package com.lastma.services;

import com.lastma.data.models.Ticket;
import java.util.ArrayList;

public interface TicketService {
    Ticket save(Ticket ticket);
    Ticket issueTicket(Ticket ticket);
    Ticket findById(int id);
    Ticket findTicketById(int id);
    ArrayList findByDriverId(int driverId);
    ArrayList findTicketsByDriverId(int driverId);
    ArrayList findByPlateNumber(String plateNumber);
    ArrayList findTicketsByPlateNumber(String plateNumber);
    ArrayList findAll();
    ArrayList findAllTickets();
    ArrayList findUnpaidTickets();
    ArrayList findPaidTickets();
    Ticket payTicket(int ticketId, double amount);
    public long count();
    public void deleteById(int id);
    public void delete(Ticket ticket);
    public void deleteAll();
    public boolean existsById(int id);
}
