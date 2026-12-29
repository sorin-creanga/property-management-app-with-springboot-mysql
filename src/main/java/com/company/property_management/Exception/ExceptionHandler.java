package com.company.property_management.Exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.util.List;
@Slf4j
@ControllerAdvice
public class ExceptionHandler   {

    @org.springframework.web.bind.annotation.ExceptionHandler (BusinessException.class)
    public ResponseEntity<List<ErrorModel>> handleBusinessException(BusinessException exceptionHandler){
        log.warn("Business exception is thrown", exceptionHandler);
        return new ResponseEntity<>(exceptionHandler.getErrors(), HttpStatus.BAD_REQUEST);
    }
}
