package com.example.Inventory_Reservation_API.service;

import com.example.Inventory_Reservation_API.dto.Status;
import com.example.Inventory_Reservation_API.entity.Product;
import com.example.Inventory_Reservation_API.entity.Reservation;
import com.example.Inventory_Reservation_API.exception.RequestRejectException;
import com.example.Inventory_Reservation_API.exception.ResourceNotFoundException;
import com.example.Inventory_Reservation_API.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ReservationService {


   private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public Reservation getReservation(Long id) {

     Reservation reservation = reservationRepository.findById(id)
             .orElseThrow(()->new ResourceNotFoundException("no reservation is available with the given id "));


     return  reservation;
    }
@Transactional
    public void cancelReservation(Long id) {

       Reservation reservation= reservationRepository.findByIdWithLock(id)
               .orElseThrow(()->new ResourceNotFoundException("no reservation is available with the given id "));




    if(reservation.getStatus()== Status.CANCELLED){


        throw new RequestRejectException("sorry we can't proceed your request because you have already cancel" +
                "the reservation ");
    }
    Product product=reservation.getProduct();



    Long quantity=reservation.getQuantity();

    Long available=product.getAvailableStock();

    product.setAvailableStock(available+quantity);

    reservation.setStatus(Status.CANCELLED);




    }
}
