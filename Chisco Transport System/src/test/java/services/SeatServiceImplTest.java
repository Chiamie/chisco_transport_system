package services;

import org.example.Main;
import org.example.data.models.*;
import org.example.data.repositories.ParkRepository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.BookTicketRequest;
import org.example.services.SeatServiceImpl;
import org.example.services.vehicleFactory.VehicleFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(classes = Main.class)
class SeatServiceImplTest {

    @Autowired
    VehicleRepository vRepository;

    @Autowired
    SeatServiceImpl seatServices;

    @Autowired
    ParkRepository parkRepository;

    @BeforeEach
    void setUp() {
        parkRepository.deleteAll();
        vRepository.deleteAll();
    }

    @Test
    void displayAvailableSeatsFor() {
        Vehicle vehicle1 = VehicleFactory.createVehicle(VehicleType.BUS);
        vehicle1.setName("danfo");
        Vehicle vehicle2 = VehicleFactory.createVehicle(VehicleType.BUS);
        vehicle2.setName("hilux");
        vRepository.save(vehicle1);
        vRepository.save(vehicle2);

        Map<Destination, List<Vehicle>> vehiclesByDestination = new HashMap<>();
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(vehicle1);
        vehicles.add(vehicle2);

        vehiclesByDestination.put(Destination.ABUJA, vehicles);


        HashMap<VehicleType, Integer> numberOfVehicles  = new HashMap<>();
        numberOfVehicles.put(VehicleType.BUS, 5);

        Park park = new Park();
        park.setName("enugu");

        park.setNumberOfVehicles(numberOfVehicles);
        park.setVehiclesByDestination(vehiclesByDestination);
        parkRepository.save(park);

        BookTicketRequest request = new BookTicketRequest();
        request.setPassengerDestination("abuja");
        request.setVehicleType("bus");
        request.setTakeOffPark("enugu");


        Seat[] actual = seatServices.displayAvailableSeatsFor(request);
        Seat[] expected = vehicle1.getSeats();


        assertArrayEquals(expected, actual);




    }
}