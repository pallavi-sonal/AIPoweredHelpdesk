package com.ticketing.dto;

public class TicketInfoResponseDTO {
    private String ticketId;
    private String ticketSummary;
    private String ticketDescription;
    private Status ticketStatus;
    private enum Status {
        NEW,
        ASSIGNED,
        IN_PROGRESS,
        RESOLVED,
        VERIFIED,
        CLOSED
    }

    public TicketInfoResponseDTO(String ticketId, String ticketSummary, String ticketDescription) {
        this.ticketId = ticketId;
        this.ticketSummary = ticketSummary;
        this.ticketDescription = ticketDescription;
        this.ticketStatus = Status.NEW;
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

    public Status getTicketStatus() {
        return ticketStatus;
    }

    public void  setTicketStatus(String ticketStatus) {
        this.ticketStatus = Status.valueOf(ticketStatus.toUpperCase());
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
