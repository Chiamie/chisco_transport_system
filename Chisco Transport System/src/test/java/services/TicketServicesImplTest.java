package services;

import org.example.Main;
import org.example.data.models.*;
import org.example.data.repositories.TicketRepository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.requests.CalculateFareRequest;
import org.example.dtos.requests.ProcessPaymentRequest;
import org.example.dtos.responses.BookTicketResponse;
import org.example.dtos.responses.CalculateFareResponse;
import org.example.dtos.responses.ProcessPaymentResponse;
import org.example.services.TicketServicesImpl;
import org.example.services.vehicleFactory.VehicleFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@SpringBootTest(classes = Main.class)
class TicketServicesImplTest {

    @Autowired
    VehicleRepository vehicleRepository;

    @Autowired
    TicketRepository ticketRepository;

    @Autowired
    TicketServicesImpl ticketServices;

    @BeforeEach
    void setUp() {
        vehicleRepository.deleteAll();
        ticketRepository.deleteAll();

    }

    @Test
    void bookTicket() {
        BookTicketRequest bookTicketRequest = new BookTicketRequest();
        bookTicketRequest.setPassengerDestination("Abuja");
        bookTicketRequest.setPassengerName("feyi");
        bookTicketRequest.setGender("female");
        bookTicketRequest.setVehicleType("bus");
        bookTicketRequest.setPassengerPhone("09876543");
        bookTicketRequest.setTakeOffPark("Enugu");

        BookTicketResponse actual = ticketServices.bookTicket(bookTicketRequest);
        double expectedFare = 45000.0;

        assertEquals(expectedFare, actual.getFare());
    }

    @Test
    void calculateFare() {
        CalculateFareRequest request = new CalculateFareRequest();
        request.setTakeOffPark("Enugu");
        request.setDestination("Abuja");

        CalculateFareResponse actual = ticketServices.calculateFare(request);
        CalculateFareResponse expected = new CalculateFareResponse();
        expected.setDestination("Abuja");
        expected.setTakeOffPark("Enugu");
        expected.setAmountToPaid("45000.0");

        assertEquals(expected, actual);
    }

    @Test
    void processPayment() {
        ProcessPaymentRequest request = new ProcessPaymentRequest();
        Vehicle vehicle1 = VehicleFactory.createVehicle(VehicleType.BUS);
        vehicle1.setName("danfo");
        Vehicle vehicle2 = VehicleFactory.createVehicle(VehicleType.BUS);
        vehicle2.setName("hilux");
        vehicleRepository.save(vehicle1);
        vehicleRepository.save(vehicle2);

        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle1);
        ticket.setTakeOffPark("Enugu");
        ticket.setDestination(Destination.valueOf("ABUJA"));
        ticket.setFare(45000.0);
        ticket.setTakeOffDate(LocalDateTime.now());
        Ticket savedTicket = ticketRepository.save(ticket);

        request.setTicketId(savedTicket.getId());
        request.setFare("45000.0");

        ProcessPaymentResponse actualResponse = ticketServices.processPayment(request);
        System.out.println(actualResponse);
        assertNotEquals(savedTicket.isPaid(), ticketRepository.findById(savedTicket.getId()).get().isPaid());
    }
}