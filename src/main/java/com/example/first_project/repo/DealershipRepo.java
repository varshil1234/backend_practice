package com.example.first_project.repo;

import com.example.first_project.entities.Dealership;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DealershipRepo extends MongoRepository<Dealership,String> {
    Optional<Dealership> findByCode(String Code);

    boolean existsByCode(String Code);

}
