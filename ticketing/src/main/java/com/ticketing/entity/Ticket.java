package com.ticketing.entity;

public class Ticket {
    private String ticketId;
    private String ticketSummary;
    private String ticketDescription;
    private enum ticketStatus {
        NEW,
        ASSIGNED,
        IN_PROGRESS,
        RESOLVED,
        VERIFIED,
        CLOSED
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
}
