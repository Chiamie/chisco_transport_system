package org.example.services;

import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.requests.CalculateFareRequest;
import org.example.dtos.requests.ProcessPaymentRequest;
import org.example.dtos.requests.ViewTicketRequest;
import org.example.dtos.responses.BookTicketResponse;
import org.example.dtos.responses.CalculateFareResponse;
import org.example.dtos.responses.ProcessPaymentResponse;
import org.example.dtos.responses.ViewTicketResponse;

public interface TicketServices {
    BookTicketResponse bookTicket(BookTicketRequest request);
    CalculateFareResponse calculateFare(CalculateFareRequest request);
    ProcessPaymentResponse processPayment(ProcessPaymentRequest request);
    ViewTicketResponse viewTicket(ViewTicketRequest request);

}
