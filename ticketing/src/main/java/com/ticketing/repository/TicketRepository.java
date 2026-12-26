package com.ticketing.repository;

import com.ticketing.entity.Ticket;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TicketRepository {

    public TicketRepository(){
        addTickets();
    }

    public List<Ticket> getTicketList() {
        return ticketList;
    }

    List<Ticket> ticketList = new ArrayList<>();
    public int counter = 1000;

    public void addTickets() {
        Ticket  ticketOne = new Ticket(String.valueOf(counter++),
                "Cancel button on main screen not " +
                        "performing any action", "SDS Home Page : Step 1. Enter the userid and password\n" +
                " Step2: Click on " + "Reports and fill the input criteria \n Step 3: Click Cancel \n Step4: Expected" +
                " to go back to home screen but remain on Reports screen" , "NEW");
        this.ticketList.add(ticketOne);
        Ticket  ticketTwo = new Ticket(String.valueOf(counter++),
                "Standard Transaction report not getting generated" ,
                """
                        Step 1: Login with userid and password
                        Step 2: From Main Menu Click Reports -> Standard Transaction Report
                        Step 3: Enter the filter criteria
                        Step 4: Click on Submit
                        Expected Result : The Report should be generated
                        Actual Result: Nothing happens.
                        """,
                "NEW"
        );
        this.ticketList.add(ticketTwo);
    }
}
