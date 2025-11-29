package org.example.services;

import org.example.data.models.Driver;
import org.example.data.repositories.DriverRespository;
import org.example.dtos.requests.RegisterDriverRequest;
import org.example.dtos.responses.RegisterDriverResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static org.example.utils.Mapper.map;

@Service
public class DriverServicesImpl implements DriverServices {
    @Autowired
    DriverRespository drivers;

    public RegisterDriverResponse registerDriver(RegisterDriverRequest request){
        Driver driver = new Driver();
        driver.setName(request.getDriverName());
        driver.setEmail(request.getDriverEmail());
        driver.setAddress(request.getDriverAddress());
        driver.setPhone(request.getDriverPhone());

        Driver savedDriver = drivers.save(driver);
        return map(savedDriver);
    }

}
