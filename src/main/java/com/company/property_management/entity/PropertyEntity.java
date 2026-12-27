package com.company.property_management.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // converts the class into a table
@Table(name = "property_table")
@Getter @Setter
@NoArgsConstructor
public class PropertyEntity {

    @Id // id column now treated as a PK
    @GeneratedValue(strategy = GenerationType.AUTO) // autogeneration of PK
    private Long Id;
    @Column (nullable = false)// making sure the title column doesn't accept null values
    private String title;
    private String description;
    private Double price;
    private String address;
}
