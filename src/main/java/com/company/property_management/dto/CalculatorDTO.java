package com.company.property_management.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculatorDTO {
    private Double param1;
    private Double param2;
    private Double param3;
    @JsonProperty ("param4")//just a test
    private Double param4;
   
    

}
