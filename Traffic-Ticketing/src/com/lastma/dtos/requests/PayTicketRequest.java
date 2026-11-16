package com.lastma.dtos.requests;

public class PayTicketRequest {
    private int ticketId;
    private double amount;

    public PayTicketRequest() {
    }

    public PayTicketRequest(int ticketId, double amount) {
        this.ticketId = ticketId;
        this.amount = amount;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "PayTicketRequest{" +
                "ticketId=" + ticketId +
                ", amount=" + amount +
                '}';
    }
}
