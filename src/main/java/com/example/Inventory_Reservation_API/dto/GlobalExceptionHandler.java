package com.example.Inventory_Reservation_API.dto;

import com.example.Inventory_Reservation_API.exception.DuplicateValueException;
import com.example.Inventory_Reservation_API.exception.RequestRejectException;
import com.example.Inventory_Reservation_API.exception.ResourceNotFoundException;
import jakarta.websocket.OnClose;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(DuplicateValueException.class)

    public ResponseEntity<Map<String,Object>> handelDuplicate(DuplicateValueException ex){

        Map<String, Object> map=new HashMap<>();
        map.put("status",409);
        map.put("timeStamp", LocalDateTime.now());
        map.put("message",ex.getMessage());

        return  ResponseEntity.status(HttpStatus.CONFLICT).body(map);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)

    public ResponseEntity<Map<String,Object>> handelDuplicate(MethodArgumentNotValidException ex){
        Map<String,String>  errors=new HashMap<>();

        ex.getBindingResult().getAllErrors()
                .forEach(el->
                        errors.put(el.getObjectName(),el.getDefaultMessage()));


        Map<String, Object> map=new HashMap<>();
        map.put("status",400);
        map.put("timeStamp", LocalDateTime.now());


        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }


      @ExceptionHandler(RequestRejectException.class)

    public ResponseEntity<Map<String,Object>> rejectRequest(RequestRejectException ex){

        Map<String, Object> map=new HashMap<>();
        map.put("status",409);
        map.put("timeStamp", LocalDateTime.now());
        map.put("message",ex.getMessage());

        return  ResponseEntity.status(HttpStatus.CONFLICT).body(map);
    }



    @ExceptionHandler(ResourceNotFoundException.class)

    public ResponseEntity<Map<String,Object>> handelUnAvailability(ResourceNotFoundException ex){

        Map<String, Object> map=new HashMap<>();
        map.put("status",404);
        map.put("timeStamp", LocalDateTime.now());
        map.put("message",ex.getMessage());

        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }
}
