package com.example.first_project.services;

import com.example.first_project.dto.AppointmentResponse;
import com.example.first_project.dto.BookAppointmentRequest;
import com.example.first_project.entities.AppointmentStatus;
import com.example.first_project.entities.Dealership;
import com.example.first_project.entities.Role;
import com.example.first_project.entities.ServiceAppointment;
import com.example.first_project.entities.User;
import com.example.first_project.entities.Vehicle;
import com.example.first_project.exception.DuplicateResourceException;
import com.example.first_project.exception.ResourceNotFoundException;
import com.example.first_project.repo.AppointmentRepo;
import com.example.first_project.repo.DealershipRepo;
import com.example.first_project.repo.UserRepo;
import com.example.first_project.repo.VehicleRepo;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final DealershipRepo dealershipRepo;
    private final UserRepo userRepo;
    private final VehicleRepo vehicleRepo;

    public AppointmentService(
            AppointmentRepo appointmentRepo,
            DealershipRepo dealershipRepo,
            UserRepo userRepo,
            VehicleRepo vehicleRepo
    ) {
        this.appointmentRepo = appointmentRepo;
        this.dealershipRepo = dealershipRepo;
        this.userRepo = userRepo;
        this.vehicleRepo = vehicleRepo;
    }

    public AppointmentResponse bookAppointment(BookAppointmentRequest request) {
        Dealership dealership = dealershipRepo.findById(request.dealershipId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealership not found"));

        if (!dealership.isActive()) {
            throw new IllegalArgumentException("Dealership is currently inactive");
        }

        User customer = userRepo.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        if (customer.getRole() != Role.CUSTOMER || !customer.getDealershipId().equals(request.dealershipId())) {
            throw new IllegalArgumentException("Invalid customer for this dealership");
        }

        Vehicle vehicle = vehicleRepo.findById(request.vehicleId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        if (!vehicle.getDealershipId().equals(request.dealershipId())
                || !vehicle.getCustomerId().equals(request.customerId())) {
            throw new IllegalArgumentException("Vehicle does not belong to this customer at this dealership");
        }

        boolean hasActiveBooking = appointmentRepo.existsByVehicleIdAndStatusIn(
                request.vehicleId(),
                List.of(AppointmentStatus.SCHEDULED, AppointmentStatus.CHECKED_IN)
        );
        if (hasActiveBooking) {
            throw new DuplicateResourceException("Vehicle already has an active service appointment");
        }

        long activeSlotBookings = appointmentRepo.countByDealershipIdAndScheduledStartAndStatusNot(
                request.dealershipId(),
                request.scheduledStart(),
                AppointmentStatus.CANCELLED
        );
        if (activeSlotBookings >= dealership.getTotalServiceBays()) {
            throw new DuplicateResourceException("No service bays available for the selected time slot");
        }

        ServiceAppointment appointment = new ServiceAppointment();
        appointment.setDealershipId(request.dealershipId());
        appointment.setCustomerId(request.customerId());
        appointment.setVehicleId(request.vehicleId());
        appointment.setServiceType(request.serviceType().trim().toUpperCase());
        appointment.setScheduledStart(request.scheduledStart());
        appointment.setStatus(AppointmentStatus.SCHEDULED);
        appointment.setCustomerNotes(request.customerNotes());

        ServiceAppointment saved = appointmentRepo.save(appointment);
        return toResponse(saved);
    }

    public List<AppointmentResponse> getAppointmentsByDealership(String dealershipId, AppointmentStatus status) {
        if (!dealershipRepo.existsById(dealershipId)) {
            throw new ResourceNotFoundException("Dealership not found");
        }

        List<ServiceAppointment> appointments = (status != null)
                ? appointmentRepo.findByDealershipIdAndStatus(dealershipId, status)
                : appointmentRepo.findByDealershipId(dealershipId);

        return appointments.stream().map(this::toResponse).toList();
    }

    public List<AppointmentResponse> getAppointmentsByCustomer(String customerId) {
        User customer = userRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        if (customer.getRole() != Role.CUSTOMER) {
            throw new IllegalArgumentException("User is not a customer");
        }

        return appointmentRepo.findByCustomerId(customerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AppointmentResponse checkInAppointment(String appointmentId) {
        ServiceAppointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new IllegalArgumentException("Only SCHEDULED appointments can be checked in");
        }

        appointment.setStatus(AppointmentStatus.CHECKED_IN);
        return toResponse(appointmentRepo.save(appointment));
    }

    public AppointmentResponse cancelAppointment(String appointmentId) {
        ServiceAppointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new IllegalArgumentException("Cannot cancel appointment in status: " + appointment.getStatus());
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        return toResponse(appointmentRepo.save(appointment));
    }

    private AppointmentResponse toResponse(ServiceAppointment a) {
        return new AppointmentResponse(
                a.getId(),
                a.getDealershipId(),
                a.getCustomerId(),
                a.getVehicleId(),
                a.getServiceType(),
                a.getScheduledStart(),
                a.getStatus(),
                a.getCustomerNotes(),
                a.getCreatedAt()
        );
    }
}