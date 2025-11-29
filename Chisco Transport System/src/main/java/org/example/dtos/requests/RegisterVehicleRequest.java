package org.example.dtos.requests;

import lombok.Data;

@Data
public class RegisterVehicleRequest {
    private String vehicleType;
    private String vehicleName;
    private String vehicleModel;
    private String vehicleColor;
    private String productionYear;

//    private String driverName;
//    private String driverAddress;
//    private String driverEmail;
//    private String driverPhone;

}
