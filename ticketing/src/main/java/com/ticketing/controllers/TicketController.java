package com.ticketing.controllers;

import com.ticketing.dto.TicketInfoRequestDTO;
import com.ticketing.dto.TicketInfoResponseDTO;
import com.ticketing.exceptions.TicketNotFoundException;
import com.ticketing.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public ResponseEntity<List<TicketInfoResponseDTO>> getTickets() {
        List<TicketInfoResponseDTO> response = ticketService.getTickets();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketInfoResponseDTO> getTicketById(@PathVariable String id) {
        TicketInfoResponseDTO responseDTO = ticketService.getTicketById(id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<String> handleTicketNotFoundException(TicketNotFoundException e) {
        String message = e.getMessage();
        System.err.println(message);
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Void> createTicket(@Validated @RequestBody TicketInfoRequestDTO ticketInfoRequestDTO){
        ticketService.createTicket(ticketInfoRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Void> updateTicket(@RequestBody TicketInfoRequestDTO ticketInfoRequestDTO){
        ticketService.updateTicket(ticketInfoRequestDTO);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable String id){
        ticketService.deleteTicket(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
