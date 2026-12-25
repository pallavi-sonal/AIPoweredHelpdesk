package com.ticketing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

enum Status {
    NEW,
    ASSIGNED,
    IN_PROGRESS,
    RESOLVED,
    VERIFIED,
    CLOSED
}

public record TicketInfoRequestDTO (
        @Valid @NotNull
        String ticketId,
        String ticketSummary,
        String ticketDescription,
        String ticketStatus
    ){

    public TicketInfoRequestDTO {
        ticketStatus = Status.valueOf(ticketStatus.toUpperCase()).toString();
    }
}