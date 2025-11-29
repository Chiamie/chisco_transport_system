package org.example.services;

import org.example.dtos.requests.RegisterDriverRequest;
import org.example.dtos.responses.RegisterDriverResponse;

public interface DriverServices {
    RegisterDriverResponse registerDriver(RegisterDriverRequest request);
}
