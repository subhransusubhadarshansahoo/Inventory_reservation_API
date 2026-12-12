package com.example.Inventory_Reservation_API.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ReservationRequestDto {

    @Email(message ="invalid email format")
    @NotBlank(message = "email is required")
    private String email;



    @Positive(message = "provide a valid quantity")
    private Long quantity;


}
