package com.example.Inventory_Reservation_API.controller;

import com.example.Inventory_Reservation_API.entity.Reservation;
import com.example.Inventory_Reservation_API.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {


private ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation>   getReservation(@PathVariable("id")Long id){

        return ResponseEntity.ok(reservationService.getReservation(id));

    }


    //cancel reservation


    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancel(@PathVariable("id") Long id){

        reservationService.cancelReservation(id);


        return ResponseEntity.ok("reservation  successfully canceled");
    }


}
