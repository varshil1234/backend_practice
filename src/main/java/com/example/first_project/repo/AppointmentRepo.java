package com.example.first_project.repo;

import com.example.first_project.entities.AppointmentStatus;
import com.example.first_project.entities.ServiceAppointment;
import java.time.Instant;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AppointmentRepo extends MongoRepository<ServiceAppointment, String> {

    long countByDealershipIdAndScheduledStartAndStatusNot(
            String dealershipId,
            Instant scheduledStart,
            AppointmentStatus status
    );

    boolean existsByVehicleIdAndStatusIn(String vehicleId, List<AppointmentStatus> statuses);

    List<ServiceAppointment> findByDealershipId(String dealershipId);

    List<ServiceAppointment> findByDealershipIdAndStatus(String dealershipId, AppointmentStatus status);

    List<ServiceAppointment> findByCustomerId(String customerId);
}