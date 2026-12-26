package com.ticketing.entity;

public class Ticket {
    private String ticketId;
    private String ticketSummary;
    private String ticketDescription;
    private String ticketStatus;

    public Ticket(String ticketId, String ticketSummary, String ticketDescription, String ticketStatus) {
        this.ticketId = ticketId;
        this.ticketSummary = ticketSummary;
        this.ticketDescription = ticketDescription;
        this.ticketStatus = ticketStatus;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getTicketSummary() {
        return ticketSummary;
    }

    public String getTicketDescription() {
        return ticketDescription;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public void setTicketSummary(String ticketSummary) {
        this.ticketSummary = ticketSummary;
    }

    public void setTicketDescription(String ticketDescription) {
        this.ticketDescription = ticketDescription;
    }

    public String getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
    }
}
