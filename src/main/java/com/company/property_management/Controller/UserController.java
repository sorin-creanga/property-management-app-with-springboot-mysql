package com.company.property_management.Controller;


import com.company.property_management.dto.PropertyDTO;
import com.company.property_management.dto.UserDTO;
import com.company.property_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/v1/user")
@RestController
public class UserController {
    @Autowired
    private UserService userService1;

    @PostMapping("/register") // post mapping endpoint
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO userEntity) {
        userEntity = userService1.register(userEntity);
        ResponseEntity<UserDTO> responseEntity = new ResponseEntity<>(userEntity, HttpStatus.CREATED);

        return responseEntity;
    }


    //@GetMapping("saveProperty")
 //   public ResponseEntity<List<PropertyDTO>> getAllProperties(){
        /**
         Function to return all properties in a list form.

         @param - not needed.
         @returns - a list of properties of ResponseEntity<> type.
         */
   /*     List<PropertyDTO> propertyList = propertyService1.getAllProperties();
        ResponseEntity<List<PropertyDTO>> responseEntity = new ResponseEntity<>(propertyList,HttpStatus.OK);
        return responseEntity;
    }
    @PutMapping("saveProperty/{propertyId}")
    public ResponseEntity updateProperty (@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
        propertyDTO = propertyService1.updateProperty(propertyDTO,propertyId);
        ResponseEntity<PropertyDTO> responseEntity = new ResponseEntity<>(propertyDTO, HttpStatus.OK);
        return responseEntity;
    }

    @PatchMapping("/saveProperty/update-description/{propId}")
    public ResponseEntity<PropertyDTO> updatePropertyDescription(@RequestBody PropertyDTO propertyDTO,@PathVariable Long propId){
        propertyDTO = propertyService1.updatePropertyDescription(propertyDTO,propId);
        ResponseEntity<PropertyDTO> responseEntity = new ResponseEntity<>(propertyDTO, HttpStatus.OK);
        return responseEntity;
    }


    @PatchMapping("/saveProperty/update-price/{propId}")
    public ResponseEntity<PropertyDTO> updatePropertyPrice(@RequestBody PropertyDTO propertyDTO,@PathVariable Long propId){
        propertyDTO = propertyService1.updatePropertyPrice(propertyDTO,propId);
        ResponseEntity<PropertyDTO> responseEntity = new ResponseEntity<>(propertyDTO, HttpStatus.OK);
        return responseEntity;
    }

    @DeleteMapping("/saveProperty/{propId}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long propId){
        propertyService1.deleteProperty(propId);
        ResponseEntity<Void> responseEntity = ResponseEntity.noContent().build();
        return responseEntity;
    }*/

}
