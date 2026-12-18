package com.company.property_management.Controller;

import com.company.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.property_management.dto.PropertyDTO;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1")


public class PropertyController {
   @Autowired // creates a singleton of type PropertyService
    private PropertyService propertyService1;


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    
   
    @PostMapping("/saveProperty") // post mapping endpoint
    public PropertyDTO saveProperty(@RequestBody PropertyDTO entity) {
    propertyService1.saveProperty(entity);
    return entity;
}
}


