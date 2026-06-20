package com.srgec.movies_app.config;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.srgec.movies_app.config.exception.UserNotFoundException;
import com.srgec.movies_app.dto.ErrorResponse;

@RestControllerAdvice
//the controller fails it will come to this 
public class CustomExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ErrorResponse handleException(RuntimeException exception){
        return new ErrorResponse(exception.getMessage());
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ErrorResponse handleUserNotFoundException(UserNotFoundException exception){
       return new ErrorResponse(exception.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex){
        return  ResponseEntity.status(400).body(new ErrorResponse(ex.getMessage()));
    }
    
}
