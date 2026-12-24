package com.ticketing.service;

import com.ticketing.dto.TicketInfoRequestDTO;
import com.ticketing.dto.TicketInfoResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {

    List<TicketInfoResponseDTO> ticketInfoResponseDTOList = new ArrayList<>();
    public int counter = 1000;

    public TicketService(){
        addTickets();
    }

    public void addTickets() {
        TicketInfoResponseDTO  ticketOne = new TicketInfoResponseDTO(String.valueOf(counter++),
                "Cancel button on main screen not " +
                        "performing any action", "SDS Home Page : Step 1. Enter the userid and password\n" +
                " Step2: Click on " + "Reports and fill the input criteria \n Step 3: Click Cancel \n Step4: Expected" +
                " to go back to home screen but remain on Reports screen" );
        this.ticketInfoResponseDTOList.add(ticketOne);
        TicketInfoResponseDTO  ticketTwo = new TicketInfoResponseDTO(String.valueOf(counter++),
                "Standard Transaction report not getting generated" ,
                """
                        Step 1: Login with userid and password
                        Step 2: From Main Menu Click Reports -> Standard Transaction Report
                        Step 3: Enter the filter criteria
                        Step 4: Click on Submit
                        Expected Result : The Report should be generated
                        Actual Result: Nothing happens.
                        """
        );
        this.ticketInfoResponseDTOList.add(ticketTwo);
    }

    public List<TicketInfoResponseDTO> getTickets() {
        return ticketInfoResponseDTOList;
    }

    public TicketInfoResponseDTO getTicketById(String id) {
        for (TicketInfoResponseDTO ticketInfoResponseDTO : ticketInfoResponseDTOList){
          if(ticketInfoResponseDTO.getTicketId().equals(id)){
              return ticketInfoResponseDTO;
          }
        }
        return null;
    }

    public void createTicket(TicketInfoRequestDTO ticketInfoRequestDTO) {
        TicketInfoResponseDTO  ticketThree = new TicketInfoResponseDTO(ticketInfoRequestDTO.getTicketId(),
                ticketInfoRequestDTO.getTicketSummary(),
                ticketInfoRequestDTO.getTicketDescription());
        this.ticketInfoResponseDTOList.add(ticketThree);
    }

    public void updateTicket(TicketInfoRequestDTO ticketInfoRequestDTO) {
        for (TicketInfoResponseDTO ticketInfoResponseDTO : ticketInfoResponseDTOList){
            if(ticketInfoResponseDTO.getTicketId().equals(ticketInfoRequestDTO.getTicketId())){
                ticketInfoResponseDTO.setTicketId(ticketInfoRequestDTO.getTicketId());
                ticketInfoResponseDTO.setTicketSummary(ticketInfoRequestDTO.getTicketSummary());
                ticketInfoResponseDTO.setTicketDescription(ticketInfoRequestDTO.getTicketDescription());
                ticketInfoResponseDTO.setTicketStatus(ticketInfoRequestDTO.getTicketStatus());
            }
        }
    }

    public void deleteTicket(String ticketId) {
        ticketInfoResponseDTOList.removeIf(ticketInfoResponseDTO -> ticketInfoResponseDTO.getTicketId().equals(ticketId));
    }
}
