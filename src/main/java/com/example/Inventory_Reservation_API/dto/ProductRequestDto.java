package com.example.Inventory_Reservation_API.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductRequestDto {

    @NotNull(message = "must need a product name")
    private String name;
    @NotNull(message = "sku is required")
    private String sku;
    @Positive(message = "available stock can't be less than 0")
    private Long availableStock;


}
