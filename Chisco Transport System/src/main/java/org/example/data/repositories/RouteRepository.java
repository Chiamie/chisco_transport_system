package org.example.data.repositories;

import org.example.data.models.Route;
import org.example.data.models.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RouteRepository extends MongoRepository<Route, String>{
}
