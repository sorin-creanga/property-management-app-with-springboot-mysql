package com.company.property_management.dto;

import lombok.Getter; // for getters and setters using Lombok
import lombok.Setter;

@Getter
@Setter
public class PropertyDTO {

    private String title;
    private String description;
    private String ownerName;
    private String ownerEmail;
    private Double price;
    private String address;



}
