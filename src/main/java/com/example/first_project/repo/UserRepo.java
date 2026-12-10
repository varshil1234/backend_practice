package com.example.first_project.repo;

import com.example.first_project.entities.Role;
import com.example.first_project.entities.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends MongoRepository<User,String> {
    Optional<User> findByDealershipIdAndEmail(String dealershipId, String email);

    boolean existsByDealershipIdAndEmail(String dealershipId, String email);

    List<User> findByDealershipId(String dealershipId);

    List<User> findByDealershipIdAndRole(String dealershipId, Role role);
}
