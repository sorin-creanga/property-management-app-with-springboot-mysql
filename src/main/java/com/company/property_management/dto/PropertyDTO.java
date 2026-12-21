package com.company.property_management.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter; // for getters and setters using Lombok
import lombok.Setter;
@Getter@Setter
public class PropertyDTO {
    private Long Id; // cover base for controller layer DTO -- loose-coupling
    private String title;
    private String description;
    @JsonProperty("owner_name")
    private String ownerName;
    @JsonProperty("owner_email")
    private String ownerEmail ;
    private Double price;
    private String address;}
