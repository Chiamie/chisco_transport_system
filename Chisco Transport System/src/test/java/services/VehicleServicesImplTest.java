package services;

import org.example.Main;
import org.example.data.models.Destination;
import org.example.data.models.Driver;
import org.example.data.models.Vehicle;
import org.example.data.models.VehicleType;
import org.example.data.repositories.DriverRespository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.AssignDriverRequest;
import org.example.dtos.requests.AssignRouteRequest;
import org.example.dtos.requests.RegisterVehicleRequest;
import org.example.dtos.responses.AssignDriverResponse;
import org.example.dtos.responses.AssignRouteResponse;
import org.example.dtos.responses.RegisterVehicleResponse;
import org.example.services.VehicleServices;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Main.class)
class VehicleServicesImplTest {
    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private DriverRespository driverRespository;

    @Autowired
    private VehicleServices vehicleServices;

    @BeforeEach
    void setUp() {
        vehicleRepository.deleteAll();
    }
    @Test
    void registerVehicle() {
        RegisterVehicleRequest request = new RegisterVehicleRequest();
        request.setVehicleName("danfo");
        request.setVehicleColor("red");
        request.setVehicleType("bus");
        request.setVehicleModel("feyi");
        request.setProductionYear("2020");

        RegisterVehicleResponse response = vehicleServices.registerVehicle(request);
        assertEquals(1, vehicleRepository.count());
        assertEquals("danfo BUS red feyi 2020", response.getVehicleDetails());
        assertFalse(response.getVehicleId().isEmpty());
    }

    @Test
    void assignDriver() {
        Vehicle vehicle = new Vehicle();
        vehicle.setName("danfo");
        vehicle.setColor("red");
        vehicle.setYear("2020");
        vehicle.setModel("feyi");
        vehicle.setVehicleType(VehicleType.BUS);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        Driver driver = new Driver();
        driverRespository.save(driver);

        AssignDriverRequest request = new AssignDriverRequest();
        request.setDriverId(driver.getId());

        AssignDriverResponse response = vehicleServices.assignDriver(request);

        Vehicle updatedVehicle = vehicleRepository.findById(savedVehicle.getId()).get();
        String expectedResponse = "null null " + updatedVehicle.getDriver().getId();


        assertEquals(1, vehicleRepository.count());
        assertEquals("danfo BUS", response.getVehicleDetails());
        assertEquals(expectedResponse, response.getDriverDetails());


//        assertEquals(vehicle.getDriver().getId(), driver.getId());
    }

    @Test
    void assignRoute(){
        Vehicle vehicle = new Vehicle();
        vehicle.setName("danfo");
        vehicle.setColor("red");
        vehicle.setYear("2020");
        vehicle.setModel("feyi");
        vehicle.setVehicleType(VehicleType.BUS);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        Driver driver = new Driver();
        driver.setName("Peter");
        driver.setPhone("081976543");
        driver.setEmail("peter@gmail.com");
        driver.setAddress("Alagomeji, Sabo");
        driverRespository.save(driver);

        AssignDriverRequest request = new AssignDriverRequest();
        request.setDriverId(driver.getId());
        vehicleServices.assignDriver(request);

        AssignRouteRequest requestForRoute = new AssignRouteRequest();
        requestForRoute.setVehicleId(savedVehicle.getId());
        requestForRoute.setDestination(Destination.ABUJA + "");
        requestForRoute.setTakeOffPark("Enugu");
        AssignRouteResponse response = vehicleServices.assignRoute(requestForRoute);

        Vehicle updatedVehicle = vehicleRepository.findById(savedVehicle.getId()).get();


        assertEquals(driver.getName(), response.getDriverName());
        assertEquals(updatedVehicle.getRoute().getRouteId(), response.getRouteId());








    }
}