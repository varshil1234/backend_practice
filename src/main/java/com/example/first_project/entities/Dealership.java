package com.example.first_project.entities;


import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="dealerships")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dealership extends BaseAuditableDocument{

    @Id
    private String id;


    @Indexed(unique = true)
    private String code;
    private String name;
    private String city;
    private int totalServiceBays;
    private boolean active=true;


    public Dealership(String normalizedCode, String name, String city, int i) {
    this.code=normalizedCode;
    this.name=name;
    this.city=city;
    this.totalServiceBays=i;
    }
}
