package com.ticketing.dto;

public class TicketInfoRequestDTO {
    private String ticketId;
    private String ticketSummary;
    private String ticketDescription;
    private String ticketStatus;
    private enum Status {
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

    public String getTicketStatus() {
        return ticketStatus;
    }

    public void  setTicketStatus(String ticketStatus) {
        this.ticketStatus = Status.valueOf(ticketStatus.toUpperCase()).toString();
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
