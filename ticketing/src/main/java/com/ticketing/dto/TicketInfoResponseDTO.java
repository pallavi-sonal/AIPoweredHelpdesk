package com.ticketing.dto;

public record TicketInfoResponseDTO(
    Integer ticketId,
    String ticketSummary,
    String ticketDescription,
    String ticketStatus
) {
    public TicketInfoResponseDTO {
        ticketStatus = com.ticketing.dto.Status.valueOf(ticketStatus.toUpperCase()).toString();
    }
}
