package com.example.first_project.entities;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@CompoundIndex(name="idx_tenant_email_unique",def="{'dealership_id':1,'email':1",unique=true)
public class User extends BaseAuditableDocument {

    @Id
    private String id;
    private String dealershipId;
    private String fullName;
    private String email;
    private String passwordHash;
    private Role role;
    private boolean active=true;

}
