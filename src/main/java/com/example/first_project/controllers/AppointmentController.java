package com.example.first_project.controllers;

import com.example.first_project.dto.AppointmentResponse;
import com.example.first_project.dto.BookAppointmentRequest;
import com.example.first_project.entities.AppointmentStatus;
import com.example.first_project.services.AppointmentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> bookAppointment(@Valid @RequestBody BookAppointmentRequest request) {
        return new ResponseEntity<>(appointmentService.bookAppointment(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getDealershipAppointments(
            @RequestParam String dealershipId,
            @RequestParam(required = false) AppointmentStatus status
    ) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByDealership(dealershipId, status));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AppointmentResponse>> getCustomerAppointments(@PathVariable String customerId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByCustomer(customerId));
    }

    @PatchMapping("/{id}/check-in")
    public ResponseEntity<AppointmentResponse> checkIn(@PathVariable String id) {
        return ResponseEntity.ok(appointmentService.checkInAppointment(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponse> cancel(@PathVariable String id) {
        return ResponseEntity.ok(appointmentService.cancelAppointment(id));
    }
}