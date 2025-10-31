package com.spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,Object>> handleRuntimeException(RuntimeException runtimeException){
        Map<String,Object> errorResponse=new HashMap<>();
        errorResponse.put("timeStamp", LocalDateTime.now());
        errorResponse.put("message", runtimeException.getMessage());
        return  new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public  ResponseEntity<Map<String,Object>> handleMethodNotSupportException(
            HttpRequestMethodNotSupportedException methodNotSupportedException
    ){
        Map<String,Object> errorResponse=new HashMap<>();
        errorResponse.put("message",methodNotSupportedException.getMessage());
        errorResponse.put("timeStamp",LocalDateTime.now());
        errorResponse.put("customMessage", "Please checkout request method");
        return new ResponseEntity<>(errorResponse,HttpStatus.METHOD_NOT_ALLOWED);

    }

}
