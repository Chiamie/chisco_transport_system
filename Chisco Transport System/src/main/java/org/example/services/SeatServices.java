package org.example.services;

import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.responses.BookTicketResponse;

public interface SeatServices {
    BookTicketResponse displayAvailableSeatsFor(BookTicketRequest request);
}
