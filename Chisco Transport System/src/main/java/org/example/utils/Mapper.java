package org.example.utils;

import org.example.data.models.*;
import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.requests.CalculateFareRequest;
import org.example.dtos.requests.ProcessPaymentRequest;
import org.example.dtos.requests.RegisterVehicleRequest;
import org.example.dtos.responses.*;

import java.time.format.DateTimeFormatter;

public class Mapper {

    public static Vehicle map(RegisterVehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setModel(request.getVehicleModel());
        vehicle.setColor(request.getVehicleColor());
        vehicle.setYear(request.getProductionYear());
        vehicle.setVehicleType(VehicleType.valueOf(request.getVehicleType().toUpperCase()));
        vehicle.setName(request.getVehicleName());

//        Driver driver = new Driver();
//        driver.setEmail(request.getDriverEmail());
//        driver.setPhone(request.getDriverPhone());
//        driver.setAddress(request.getDriverAddress());
//        driver.setName(request.getDriverName());

//        vehicle.setDriver(driver);
        return vehicle;
    }

    public static RegisterVehicleResponse map(Vehicle savedVehicle) {
        RegisterVehicleResponse response = new RegisterVehicleResponse();
        response.setVehicleId(savedVehicle.getId());
//      response.setDriverDetails(savedVehicle.getDriver().getName() + " " + savedVehicle.getDriver().getPhone() + " " + savedVehicle.getDriver().getEmail());
        response.setVehicleDetails(savedVehicle.getName() + " " + savedVehicle.getVehicleType() + " " + savedVehicle.getColor() + " " + savedVehicle.getModel() + " " + savedVehicle.getYear());
        return response;
    }

    public static RegisterDriverResponse map(Driver savedDriver) {
        RegisterDriverResponse response = new RegisterDriverResponse();
        response.setDriverId(savedDriver.getId());
        response.setDriverDetails(savedDriver.getName() + " " + savedDriver.getPhone() + " " + savedDriver.getEmail());
        return response;
    }

    public static AssignDriverResponse mapToAssignDriverResponse(Vehicle savedVehicle) {
        AssignDriverResponse response = new AssignDriverResponse();
        response.setVehicleDetails(savedVehicle.getName() + " " + savedVehicle.getVehicleType().toString());
        response.setDriverDetails(savedVehicle.getDriver().getName() + " " + savedVehicle.getDriver().getPhone() + " " + savedVehicle.getDriver().getId());
        return response;
    }

    public static Ticket map(BookTicketRequest request) {
        Ticket ticket = new Ticket();
        Passenger passenger = new Passenger();
        passenger.setName(request.getPassengerName());
        passenger.setPhone(request.getPassengerPhone());
        passenger.setGender(request.getGender());

        ticket.setPassenger(passenger);
        ticket.setDestination(Destination.valueOf(request.getPassengerDestination().toUpperCase()));

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType(VehicleType.valueOf(request.getVehicleType().toUpperCase()));
        ticket.setVehicle(vehicle);

        ticket.setTakeOffPark(request.getTakeOffPark());

        return ticket;
    }

    public static BookTicketResponse map(Ticket savedTicket) {
        BookTicketResponse response = new BookTicketResponse();
        response.setTicketId(savedTicket.getId());
        response.setPassengerName(savedTicket.getPassenger().getName());
        response.setTakeOffPark(savedTicket.getTakeOffPark());
        response.setDestination(savedTicket.getDestination() + "");
        response.setFare(savedTicket.getFare());
        response.setVehicleType(savedTicket.getVehicle().getVehicleType() + "");
        response.setDateOfBooking(DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy, hh:mm a").format(savedTicket.getDateOfBooking()));
        return response;
    }

    public static AssignRouteResponse mapToAssignRoute(Vehicle savedVehicle){
        AssignRouteResponse response = new AssignRouteResponse();
        response.setRouteId(savedVehicle.getRoute().getRouteId());
        response.setRouteName(savedVehicle.getRoute().getRouteName());
        response.setDriverName(savedVehicle.getDriver().getName());

        return  response;
    }

    public static CalculateFareResponse map(String calculatedFare){
        CalculateFareResponse response = new CalculateFareResponse();
        String[] responseFields = calculatedFare.split(" ");
        response.setTakeOffPark(responseFields[0]);
        response.setDestination(responseFields[1]);
        response.setAmountToPaid(responseFields[2]);
        return response;
    }

    public static ProcessPaymentResponse mapToProcessPayment (Ticket foundTicket){
        ProcessPaymentResponse response = new ProcessPaymentResponse();
        response.setTicketDetails("Ticket ID: " +
                foundTicket.getId() + " " + "Park: " + foundTicket.getTakeOffPark() + " " +
                "Destination: " + foundTicket.getDestination() + " " +
                "Date: " + DateTimeFormatter.ofPattern("EEE, yy/MM/dd hh:mm:ss a").format(foundTicket.getTakeOffDate()) + " " +
                "Paid: " + foundTicket.hasPaid() + " " + "Amount Paid: " + foundTicket.getFare());
        return response;
    }

}
