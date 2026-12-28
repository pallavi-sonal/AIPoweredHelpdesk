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

@Service
public class TicketService {


    private final TicketRepository ticketRepository;

    @Autowired
    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<TicketInfoResponseDTO> getTickets() {
        List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
        for (Ticket ticket : ticketRepository.getTicketList()){
            ticketInfoResponseDTOList.add(new TicketInfoResponseDTO(ticket.getTicketId(),
                    ticket.getTicketSummary(),
                    ticket.getTicketDescription(),
                    ticket.getTicketStatus()
            ));
        }
        return ticketInfoResponseDTOList;
    }

    public TicketInfoResponseDTO getTicketById(String id) {
        for (Ticket ticket : ticketRepository.getTicketList()){
          if(ticket.getTicketId().equals(id)){
              return new TicketInfoResponseDTO(ticket.getTicketId(),
                      ticket.getTicketSummary(),
                      ticket.getTicketDescription(),
                      ticket.getTicketStatus()
              );
          }
        }
        throw new TicketNotFoundException();
    }


    public void createTicket(TicketInfoRequestDTO ticketInfoRequestDTO) {
        ticketRepository.getTicketList().add(new Ticket(ticketInfoRequestDTO.ticketId(),
                ticketInfoRequestDTO.ticketSummary(),
                ticketInfoRequestDTO.ticketDescription(),
                "NEW"));
    }

    public void updateTicket(TicketInfoRequestDTO ticketInfoRequestDTO) {
        //TO-DO : Update this once use JPA
        List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
        for (Ticket ticket : ticketRepository.getTicketList()){
            if(ticket.getTicketId().equals(ticketInfoRequestDTO.ticketId())){
                ticket.setTicketId(ticketInfoRequestDTO.ticketId());
                ticket.setTicketSummary(ticketInfoRequestDTO.ticketSummary());
                ticket.setTicketDescription(ticketInfoRequestDTO.ticketDescription());
                ticket.setTicketStatus(ticketInfoRequestDTO.ticketStatus());
            }
        }
    }

    public void deleteTicket(String ticketId) {
        ticketRepository.getTicketList().removeIf(
                ticket -> ticket.getTicketId().equals(ticketId));
    }

    public List<TicketInfoResponseDTO> getTicketListByStatus(String status) {
        List<Ticket> ticketList = new ArrayList<>();
        ticketList= ticketRepository.getTicketList().stream().filter(
                ticket -> ticket.getTicketStatus().equals(status)
        ).toList();
        List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
        ticketList.forEach(t -> ticketInfoResponseDTOList.add(
                new TicketInfoResponseDTO(t.getTicketId(), t.getTicketSummary(),
                        t.getTicketDescription(), t.getTicketStatus())
        ));
        return ticketInfoResponseDTOList;
    }
}
