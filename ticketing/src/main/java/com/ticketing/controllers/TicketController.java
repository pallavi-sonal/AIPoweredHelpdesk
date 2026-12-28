package com.ticketing.controllers;

import com.ticketing.dto.TicketInfoRequestDTO;
import com.ticketing.dto.TicketInfoResponseDTO;
import com.ticketing.exceptions.TicketNotFoundException;
import com.ticketing.repository.TicketRepository;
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

    private final TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public ResponseEntity<List<TicketInfoResponseDTO>> getTickets() {
        List<TicketInfoResponseDTO> response = ticketService.getTickets();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<TicketInfoResponseDTO> getTicketById(@PathVariable String id) {
        TicketInfoResponseDTO responseDTO = ticketService.getTicketById(id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TicketInfoResponseDTO>> getTicketsByStatus(@PathVariable String status) {
        List<TicketInfoResponseDTO> responseDTOList = ticketService.getTicketListByStatus(status.toUpperCase());
        return new ResponseEntity<>(responseDTOList, HttpStatus.OK);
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
