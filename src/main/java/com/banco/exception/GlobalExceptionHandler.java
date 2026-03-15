package com.banco.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CaracterFaltante.class)
    public ResponseEntity<String> handleCaracterFaltante(CaracterFaltante caracterFaltante){
        return new ResponseEntity<>(caracterFaltante.toString(), HttpStatus.BAD_REQUEST);
    }

}
