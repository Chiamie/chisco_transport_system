package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Passenger {
    @Id
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
    private String gender;
    private Ticket ticket;
}
