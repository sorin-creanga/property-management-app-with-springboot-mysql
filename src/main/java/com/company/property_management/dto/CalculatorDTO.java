package com.company.property_management.dto;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/calculator")//class level mapping of url to a control level class
public class CalculatorDTO {

    @GetMapping("/add")//method mapping url to a controller function
    public Double add(@RequestParam Double param1, @RequestParam Double param2) {
        return param1+param2;
       
    }
    
   
    

}
