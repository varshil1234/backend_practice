package com.example.first_project.entities;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document
@Data
@CompoundIndex(name = "idx_tenant_slot_status", def = "{'dealershipId': 1, 'scheduledStart': 1, 'status': 1}")

public class ServiceAppointment extends BaseAuditableDocument{

    @Id
    private String id;
    private String dealershipId;
    private String customerId;
    private String vehicleId;
    private String serviceType;
    private Instant scheduledStart;
    private AppointmentStatus status;
    private String customerNotes;

}
