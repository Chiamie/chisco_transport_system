package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Admin {
    private String name;
    private String gender;
    private String email;
    private String password;
    @Id
    private String id;
    private String contact;

}
