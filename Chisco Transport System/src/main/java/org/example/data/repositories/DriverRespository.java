package org.example.data.repositories;

import org.example.data.models.Driver;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRespository extends MongoRepository<Driver, String> {
}
