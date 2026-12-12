package com.example.Inventory_Reservation_API.controller;

import com.example.Inventory_Reservation_API.dto.ProductRequestDto;
import com.example.Inventory_Reservation_API.dto.ReservationRequestDto;
import com.example.Inventory_Reservation_API.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody ProductRequestDto productRequestDto) {


        productService.createProduct(productRequestDto);


        return ResponseEntity.ok("product is successfully created");

    }


    //reserve a product


    @PostMapping("/{id}/reservation")
    public ResponseEntity<String> reserveProduct
            (@RequestBody ReservationRequestDto reservationRequestDto,
             @PathVariable("id") Long id) {


        productService.reserve(reservationRequestDto,id);

        return  ResponseEntity.status(HttpStatus.CREATED).body("product reservation is  successful");
    }


}
