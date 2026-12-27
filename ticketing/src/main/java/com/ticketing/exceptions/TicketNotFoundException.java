package com.ticketing.exceptions;

public class TicketNotFoundException extends RuntimeException {
    public String getMessage() {
        return "Ticket not found";
    }
}
