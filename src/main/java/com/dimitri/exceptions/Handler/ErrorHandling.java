package com.dimitri.exceptions.Handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ErrorHandling {
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<Object> handleArithmeticException(ArithmeticException error){
        return new ResponseEntity<>("Error: division by zero not allowed", HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> HandlerNullPointException(NullPointerException error){
        return new ResponseEntity<>("Error: The variable value must not be null.", HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<String> HandlerNullPointException(NumberFormatException error){
        return new ResponseEntity<>("Error: The format value is incorret .", HttpStatus.BAD_REQUEST);
    }
}
