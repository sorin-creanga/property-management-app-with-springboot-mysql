package com.company.property_management.Controller;

import com.company.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.company.property_management.dto.PropertyDTO;

import java.util.List;


@RestController
@RequestMapping("api/v1")


public class PropertyController {
    @Autowired // creates a singleton of type PropertyService
    private PropertyService propertyService1;


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    
   
    @PostMapping("/savePropert  y") // post mapping endpoint
    public ResponseEntity<PropertyDTO> saveProperty(@RequestBody PropertyDTO entity) {
    entity = propertyService1.saveProperty(entity);
    ResponseEntity<PropertyDTO> responseEntity = new ResponseEntity<>(entity, HttpStatus.CREATED);

    return responseEntity;
}
    @GetMapping("saveProperty")
    public ResponseEntity<List<PropertyDTO>> getAllProperties(){
            /**
            Function to return all properties in a list form.

             @param - not needed.
             @returns - a list of properties of ResponseEntity<> type.
        */
        List<PropertyDTO> propertyList = propertyService1.getAllProperties();
        ResponseEntity<List<PropertyDTO>> responseEntity = new ResponseEntity<>(propertyList,HttpStatus.OK);
        return responseEntity;
    }
    @PostMapping("saveProperty/{propertyId}")
    public ResponseEntity updateProperty (@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
        propertyDTO = propertyService1.updateProperty(propertyDTO,propertyId);
        ResponseEntity<PropertyDTO> responseEntity = new ResponseEntity<>(propertyDTO, HttpStatus.CREATED);
        return responseEntity;
    }













}


