package com.company.property_management.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.property_management.dto.PropertyDTO;

import org.apache.catalina.authenticator.jaspic.PersistentProviderRegistrations.Property;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1")


public class PropertyController {


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    
   
    @PostMapping("/saveProperty")
    public PropertyDTO saveProperty(@RequestBody PropertyDTO entity) {

    return entity;
}
}


