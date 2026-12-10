package com.company.property_management.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/v1")


public class PropertyController {


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
        
    }


