package com.company.property_management.Controller;
import org.springframework.web.bind.annotation.RestController;

import com.company.property_management.dto.CalculatorDTO;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1/calculator")//class level mapping of url to a control level class

public class CalculatorControler {

    @GetMapping("/add")//method mapping url to a controller function    
    public Double add(@RequestParam ("param1") Double param1, @RequestParam ("param2") Double param2) {
        return param1+param2;
       
    }



    @GetMapping("/substract/{param1}/{param2}") // map the values with part variable method
    public Double subsctract(@PathVariable ("param1") Double param1,@PathVariable ("param2") Double param2) {
        Double result = null;
        if (param1 > param2){ result = param1-param2;}
        else{result = param2-param1;}

        return result;
    }
    
    @PostMapping("/mul")
public ResponseEntity<Double> multiply(@RequestBody CalculatorDTO calculatorDTO) {

    Double result = calculatorDTO.getParam1() * calculatorDTO.getParam2();

    ResponseEntity<Double> responseEntity =
        new ResponseEntity<>(result, HttpStatus.CREATED);

    return responseEntity;
}
    
   
    


}
