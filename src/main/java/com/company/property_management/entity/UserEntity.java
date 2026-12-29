package com.company.property_management.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "owner_table")
@Getter
@Setter
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;
    @JsonProperty("owner_name")
    private String ownerName;

    @Column (unique = true, nullable = false) // making sure no duplicates
    @Email(message = "@ - Invalid email")  @JsonProperty("owner_email") //keep json property to ensure proper @Table convertion
    @NotBlank(message = "Email is required")//checks email validation
    private String ownerEmail;
    private String phone;
    private String password;

}
