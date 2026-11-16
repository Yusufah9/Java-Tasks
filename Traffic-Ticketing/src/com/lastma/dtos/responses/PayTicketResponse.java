package com.lastma.dtos.responses;

public class PayTicketResponse {
    private int ticketId;
    private double fineAmount;
    private double amountPaid;
    private double balance;
    private boolean isPaid;
    private String message;

    public PayTicketResponse() {
    }

    public PayTicketResponse(int ticketId, double fineAmount, double amountPaid, double balance, boolean isPaid, String message) {
        this.ticketId = ticketId;
        this.fineAmount = fineAmount;
        this.amountPaid = amountPaid;
        this.balance = balance;
        this.isPaid = isPaid;
        this.message = message;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "PayTicketResponse{" +
                "ticketId=" + ticketId +
                ", fineAmount=" + fineAmount +
                ", amountPaid=" + amountPaid +
                ", balance=" + balance +
                ", isPaid=" + isPaid +
                ", message='" + message + '\'' +
                '}';
    }
}
