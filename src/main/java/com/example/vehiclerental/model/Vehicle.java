package com.example.vehiclerental.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehicles")
@Builder
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @NotBlank(message = "Vehicle name is required")
    private String name;

    @NotBlank(message = "Model is required")
    private String model;

    @NotBlank(message = "Type is required (e.g., Tractor, Car, Bike)")
    private String type;

    @Positive(message = "Price per day must be greater than zero")
    private double pricePerDay;

    @NotBlank(message = "ProviderName is required")
    @Column(nullable = false)
    private String providerName;

    @NotBlank(message = "Provider contact is required")
    @Column(nullable = false)
     private String providerContact;

    @NotBlank(message = "Area is required")
    private String area;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "State is required")
    private String state;

    @Pattern(regexp = "\\d{6}", message = "Pincode must be 6 digits")
    private String pincode;
      @Lob
      @Column(columnDefinition = "LONGBLOB")
     private byte[] image;
//
//@OneToMany(mappedBy = "vehicle",cascade = CascadeType.ALL)
//    @ToString.Exclude
//    private List<Booking> bookings;

}