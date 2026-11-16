package com.lastma.services;

import com.lastma.data.models.Ticket;
import com.lastma.data.repositories.TicketRepository;
import com.lastma.data.repositories.TicketRepositoryImpl;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.PayTicketRequest;
import com.lastma.utils.Mapper;
import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class TicketServiceImpl implements TicketService {
    private TicketRepository ticketRepository = new TicketRepositoryImpl();

    public TicketServiceImpl() {
    }

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket save(Ticket ticket) {
        if (ticket == null) {
            return null;
        }
        if (ticket.getFineAmount() <= 0 && ticket.getViolationType() != null) {
            ticket.setFineAmount(ticket.getViolationType().getDefaultFineAmount());
        }
        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket issueTicket(Ticket ticket) {
        return save(ticket);
    }

    @Override
    public Ticket issueTicket(IssueTicketRequest request) {
        if (request == null) {
            return null;
        }
        Ticket ticket = Mapper.map(request);
        return save(ticket);
    }

    @Override
    public Ticket findById(int id) {
        return ticketRepository.findById(id);
    }

    @Override
    public Ticket findTicketById(int id) {
        return findById(id);
    }

    @Override
    public ArrayList findByDriverId(int driverId) {
        return ticketRepository.findByDriverId(driverId);
    }

    @Override
    public ArrayList findTicketsByDriverId(int driverId) {
        return findByDriverId(driverId);
    }

    @Override
    public ArrayList findByPlateNumber(String plateNumber) {
        if (plateNumber == null) {
            return new ArrayList();
        }
        return ticketRepository.findByPlateNumber(plateNumber);
    }

    @Override
    public ArrayList findTicketsByPlateNumber(String plateNumber) {
        return findByPlateNumber(plateNumber);
    }

    @Override
    public ArrayList findAll() {
        return ticketRepository.findAll();
    }

    @Override
    public ArrayList findAllTickets() {
        return findAll();
    }

    @Override
    public ArrayList findUnpaidTickets() {
        ArrayList allTickets = ticketRepository.findAll();
        ArrayList unpaidTickets = new ArrayList();
        for (int count = 0; count < allTickets.size(); count++) {
            Ticket ticket = (Ticket) allTickets.get(count);
            if (!ticket.isPaid()) {
                unpaidTickets.add(ticket);
            }
        }
        return unpaidTickets;
    }

    @Override
    public ArrayList findPaidTickets() {
        ArrayList allTickets = ticketRepository.findAll();
        ArrayList paidTickets = new ArrayList();
        for (int count = 0; count < allTickets.size(); count++) {
            Ticket ticket = (Ticket) allTickets.get(count);
            if (ticket.isPaid()) {
                paidTickets.add(ticket);
            }
        }
        return paidTickets;
    }

    @Override
    public Ticket payTicket(int ticketId, double amount) {
        Ticket ticket = findById(ticketId);
        if (ticket == null || ticket.isPaid() || amount <= 0) {
            return null;
        }

        double newAmountPaid = ticket.getAmountPaid() + amount;
        ticket.setAmountPaid(newAmountPaid);
        if (ticket.getAmountPaid() >= ticket.getFineAmount()) {
            ticket.setPaid(true);
        }

        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket payTicket(PayTicketRequest request) {
        if (request == null) {
            return null;
        }
        return payTicket(request.getTicketId(), request.getAmount());
    }

    @Override
    public long count() {
        return ticketRepository.count();
    }

    @Override
    public void deleteById(int id) {
        ticketRepository.deleteById(id);
    }

    @Override
    public void delete(Ticket ticket) {
        ticketRepository.delete(ticket);
    }

    @Override
    public void deleteAll() {
        ticketRepository.deleteAll();
    }

    @Override
    public boolean existsById(int id) {
        return ticketRepository.existsById(id);
    }
}
