package com.example.Tourist.Modal;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private Integer touristId;

    @NotNull
    private Integer packageId;

    private String bookingDate;

    private Integer numberOfPeople;

    private Double totalPrice;
}