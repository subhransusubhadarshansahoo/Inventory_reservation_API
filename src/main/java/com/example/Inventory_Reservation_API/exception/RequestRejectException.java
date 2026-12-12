package com.example.Inventory_Reservation_API.exception;

public class RequestRejectException  extends RuntimeException{

    public RequestRejectException(String message) {
        super(message);
    }
}
