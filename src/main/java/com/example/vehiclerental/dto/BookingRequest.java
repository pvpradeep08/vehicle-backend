package com.example.vehiclerental.dto;

import com.example.vehiclerental.model.Booking;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {

    private Long userId;
    private Long vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    @NotNull(message = "Booking date required")
    private LocalDate bookingDate;
}
