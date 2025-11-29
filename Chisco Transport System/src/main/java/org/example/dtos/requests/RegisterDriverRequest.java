package org.example.dtos.requests;

import lombok.Data;

@Data
public class RegisterDriverRequest {
    private String driverName;
    private String driverAddress;
    private String driverEmail;
    private String driverPhone;
}
