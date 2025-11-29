package org.example.services;

import org.example.data.models.*;
import org.example.data.repositories.ParkRepository;
import org.example.data.repositories.TicketRepository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.*;
import org.example.dtos.responses.*;
import org.example.services.fareLogic.FareCalculator;
import org.example.services.fareLogic.FareFactory;
import org.example.services.fareLogic.FareStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Optional;

import static org.example.utils.Mapper.map;
import static org.example.utils.Mapper.mapToProcessPayment;

@Service
public class TicketServicesImpl implements TicketServices {

    @Autowired
    private TicketRepository tickets;

    @Autowired
    private VehicleRepository vehicles;

    @Autowired
    private ParkRepository parks;

    @Autowired
    private SeatServiceImpl seatService;

    @Autowired
    private FareFactory fareFactory;


    public BookTicketResponse bookTicket(BookTicketRequest request){
        Ticket ticket = map(request);
        Ticket savedTicket = tickets.save(ticket);
        calculateTransportFare(request, savedTicket);
        return map(savedTicket);
    }

    public CalculateFareResponse calculateFare(CalculateFareRequest request){
        double calculatedFare = calculateTransportFare(request);
        String calculatedBill = request.getTakeOffPark() + " " + request.getDestination() + " " + calculatedFare;
        return map(calculatedBill);
    }

    public ProcessPaymentResponse processPayment(ProcessPaymentRequest request){
        Optional<Ticket> ticket = tickets.findById(request.getTicketId());
        if(ticket.isEmpty()){
            throw new IllegalArgumentException("Ticket does not exist");
        }
        Ticket foundTicket = ticket.get();
        if(!Double.valueOf(request.getFare()).equals(foundTicket.getFare()))
            throw new IllegalArgumentException("Invalid fare amount");

        foundTicket.setPaid(true);
        System.out.println("Ticket Paid: " + foundTicket.getFare());
        Ticket savedTicket = tickets.save(foundTicket);
        return mapToProcessPayment(savedTicket);
    }

    @Override
    public ViewTicketResponse viewTicket(ViewTicketRequest request) {
        return null;
    }


    private double calculateTransportFare(CalculateFareRequest request) {
        FareStrategy fareStrategy = fareFactory.getFareStrategy(request.getTakeOffPark());
        FareCalculator calculate = new FareCalculator(fareStrategy);
        double transportFare = calculate.calculateFare(Destination.valueOf(request.getDestination().toUpperCase()));
        return transportFare;
    }

    private void calculateTransportFare(BookTicketRequest request, Ticket savedTicket) {
        FareStrategy fareStrategy = fareFactory.getFareStrategy(request.getTakeOffPark());
        FareCalculator calculate = new FareCalculator(fareStrategy);
        double transportFare = calculate.calculateFare(Destination.valueOf(request.getPassengerDestination().toUpperCase()));
        savedTicket.setFare(transportFare);
    }

    public SettleTicketResponse settleTicket (SettleTicketRequest request){

        return null;
    }

}
