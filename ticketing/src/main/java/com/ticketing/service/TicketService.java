package com.ticketing.service;

import com.ticketing.dto.TicketInfoRequestDTO;
import com.ticketing.dto.TicketInfoResponseDTO;
import com.ticketing.entity.Ticket;
import com.ticketing.exceptions.TicketNotFoundException;
import com.ticketing.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {


    private final TicketRepository ticketRepository;

    @Autowired
    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<TicketInfoResponseDTO> getTickets() {
        List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
        for (Ticket ticket : ticketRepository.findAll()) {
            ticketInfoResponseDTOList.add(new TicketInfoResponseDTO(ticket.getTicketId(),
                    ticket.getTicketSummary(),
                    ticket.getTicketDescription(),
                    ticket.getTicketStatus()
            ));
        }
        return ticketInfoResponseDTOList;
    }

    public TicketInfoResponseDTO getTicketById(Integer id) {
        Optional<Ticket> optionalTicket = ticketRepository.findById(id);
        if (optionalTicket.isPresent()) {
            Ticket ticket = optionalTicket.get();
            return new TicketInfoResponseDTO(
                    ticket.getTicketId(),
                    ticket.getTicketSummary(),
                    ticket.getTicketDescription(),
                    ticket.getTicketStatus()
            );
        }else
            throw new TicketNotFoundException("Ticket with ID :" + id + " not found");
        }

    public void createTicket(TicketInfoRequestDTO ticketInfoRequestDTO) {
        Ticket ticket = new Ticket();
        ticket.setTicketSummary(ticketInfoRequestDTO.ticketSummary());
        ticket.setTicketDescription(ticketInfoRequestDTO.ticketDescription());
        ticket.setTicketStatus("NEW");
        ticketRepository.save(ticket);
    }

    public void updateTicket(Integer id, TicketInfoRequestDTO ticketInfoRequestDTO) {
        Ticket ticket = ticketRepository
                .findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket with ID :" + id + " not found"));
        ticket.setTicketSummary(ticketInfoRequestDTO.ticketSummary());
        ticket.setTicketDescription(ticketInfoRequestDTO.ticketDescription());
        ticket.setTicketStatus(ticketInfoRequestDTO.ticketStatus());
        ticketRepository.save(ticket);
    }

    public void deleteTicket(Integer ticketId) {
        ticketRepository
                .findById(ticketId).orElseThrow(() -> new TicketNotFoundException("Ticket with ID :" + ticketId + " not found"));
        ticketRepository.deleteById(ticketId);
    }

    public List<TicketInfoResponseDTO> getTicketListByStatus(String status) {
        List<Ticket> ticketList = ticketRepository
                .findByTicketStatus(status).stream().toList();
        List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            ticketInfoResponseDTOList.add(new TicketInfoResponseDTO(
                    ticket.getTicketId(),
                    ticket.getTicketSummary(),
                    ticket.getTicketDescription(),
                    ticket.getTicketStatus()
            ));
        }
        return ticketInfoResponseDTOList;
    }
}
