package com.example.Inventory_Reservation_API.service;

import com.example.Inventory_Reservation_API.dto.ProductRequestDto;
import com.example.Inventory_Reservation_API.dto.ReservationRequestDto;
import com.example.Inventory_Reservation_API.dto.Status;
import com.example.Inventory_Reservation_API.entity.Product;
import com.example.Inventory_Reservation_API.entity.Reservation;
import com.example.Inventory_Reservation_API.exception.DuplicateValueException;
import com.example.Inventory_Reservation_API.exception.RequestRejectException;
import com.example.Inventory_Reservation_API.exception.ResourceNotFoundException;
import com.example.Inventory_Reservation_API.repository.ProductRepository;
import com.example.Inventory_Reservation_API.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {


    private final ProductRepository productRepository;


    private  final ReservationRepository reservationRepository;

    public ProductService(ProductRepository productRepository,ReservationRepository reservationRepository) {
        this.productRepository = productRepository;
        this.reservationRepository=reservationRepository;
    }
@Transactional
    public void createProduct(ProductRequestDto productRequestDto) {

        if(productRepository.existsBySku(productRequestDto.getSku())){

            throw new DuplicateValueException("duplicate sku found");
        }


        Product product=new Product();
        product.setName(productRequestDto.getName());
        product.setSku(productRequestDto.getSku());
        product.setAvailableStock(productRequestDto.getAvailableStock());

        productRepository.save(product);






    }


@Transactional
    public void reserve(ReservationRequestDto rd, Long id) {


    System.out.println(Thread.currentThread().getName()+" trying to reserve the product");

         Product product=productRepository.findByIdWithLock(id)
                 .orElseThrow(()->new ResourceNotFoundException("resource is not available"));

    System.out.println(Thread.currentThread().getName()+" access the lock");



       if(rd.getQuantity()>product.getAvailableStock() || product.getAvailableStock()==0){

           throw new RequestRejectException("sorry we can't proceed your request ");
       }


    Reservation reservation=new Reservation();

       reservation.setProduct(product);
       reservation.setEmail(rd.getEmail());
       reservation.setStatus(Status.CONFIRMED);
       reservation.setQuantity(rd.getQuantity());


       product.setAvailableStock(product.getAvailableStock()-rd.getQuantity());



         reservationRepository.save(reservation);



    }
}
