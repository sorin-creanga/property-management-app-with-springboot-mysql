package com.company.property_management.Controller;

import com.company.property_management.service.PropertyService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.company.property_management.dto.PropertyDTO;

import java.util.List;


@RestController
@RequestMapping("api/v1")


public class PropertyController {


    private final PropertyService propertyService1;

    PropertyController(PropertyService propertyService){
        this.propertyService1 = propertyService;
    }


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    
   
    @PostMapping("/saveProperty") // post mapping endpoint
    public ResponseEntity<PropertyDTO> saveProperty(@RequestBody PropertyDTO entity) {
    entity = propertyService1.saveProperty(entity);
    return new ResponseEntity<>(entity, HttpStatus.CREATED);
}
    @GetMapping("saveProperty")
    public ResponseEntity<List<PropertyDTO>> getAllProperties(){
            /**
            Function to return all properties in a list form.

             @param - not needed.
             @returns - a list of properties of ResponseEntity<> type.
        */
        List<PropertyDTO> propertyList = propertyService1.getAllProperties();
        return new ResponseEntity<>(propertyList,HttpStatus.OK);

    }
    @PutMapping("saveProperty/{propertyId}")
    public ResponseEntity updateProperty (@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
        propertyDTO = propertyService1.updateProperty(propertyDTO,propertyId);
        return new ResponseEntity<>(propertyDTO, HttpStatus.OK);

    }

    @PatchMapping("/saveProperty/update-description/{propId}")
    public ResponseEntity<PropertyDTO> updatePropertyDescription(@RequestBody PropertyDTO propertyDTO,@PathVariable Long propId){
        propertyDTO = propertyService1.updatePropertyDescription(propertyDTO,propId);
        return new ResponseEntity<>(propertyDTO, HttpStatus.OK);

    }


    @PatchMapping("/saveProperty/update-price/{propId}")
    public ResponseEntity<PropertyDTO> updatePropertyPrice(@RequestBody PropertyDTO propertyDTO,@PathVariable Long propId){
        propertyDTO = propertyService1.updatePropertyPrice(propertyDTO,propId);
        return new ResponseEntity<>(propertyDTO, HttpStatus.OK);

    }

    @DeleteMapping("/saveProperty/{propId}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long propId){
        propertyService1.deleteProperty(propId);
        return ResponseEntity.noContent().build();

    }











}


