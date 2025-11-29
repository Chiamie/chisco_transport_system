package org.example.controllers;

import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.requests.CalculateFareRequest;
import org.example.dtos.requests.ProcessPaymentRequest;
import org.example.dtos.requests.ViewTicketRequest;
import org.example.dtos.responses.BookTicketResponse;
import org.example.dtos.responses.CalculateFareResponse;
import org.example.dtos.responses.ProcessPaymentResponse;
import org.example.dtos.responses.ViewTicketResponse;
import org.example.services.TicketServices;
import org.example.services.TicketServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Autowired
    private TicketServices ticketServices;

    public BookTicketResponse bookTicket(BookTicketRequest request){
        return ticketServices.bookTicket(request);
    }

    public CalculateFareResponse calculateFare(CalculateFareRequest request){
        return ticketServices.calculateFare(request);
    }

    public ProcessPaymentResponse processPayment(ProcessPaymentRequest request){
        return ticketServices.processPayment(request);
    }

    public ViewTicketResponse viewTicket(ViewTicketRequest request){
        return ticketServices.viewTicket(request);
    }
}
