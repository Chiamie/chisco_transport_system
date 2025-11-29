package org.example.dtos.requests;

import lombok.Data;

@Data
public class ProcessPaymentRequest {
    String fare;
    String ticketId;
}
