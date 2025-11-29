package org.example.data.repositories;

import org.example.data.models.Park;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkRepository extends MongoRepository<Park,String> {
}
