package com.ticketing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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

        @NotBlank
        String ticketSummary,

        @NotBlank
        String ticketDescription,

        @NotBlank
        String ticketStatus
    ){

    public TicketInfoRequestDTO {
        ticketStatus = Status.valueOf(ticketStatus.toUpperCase()).toString();
    }
}