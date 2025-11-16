package com.example.vehiclerental.controller;

import com.example.vehiclerental.model.Vehicle;
import com.example.vehiclerental.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping(value = "/add", consumes = {"multipart/form-data"})
    public ResponseEntity<Vehicle> addVehicle(
            @RequestPart("vehicle") String vehicleJson,
            @RequestPart(value = "image", required = false) MultipartFile imageFile
    ) throws IOException {
        Vehicle vehicle = com.fasterxml.jackson.databind.json.JsonMapper.builder()
                .findAndAddModules()
                .build()
                .readValue(vehicleJson, Vehicle.class);

        Vehicle savedVehicle = vehicleService.addVehicle(vehicle, imageFile);
        return ResponseEntity.ok(savedVehicle);
    }


//    public ResponseEntity<?> addVehicle(
//            @RequestPart("vehicle") String vehicleJsonStr, // accept as String
//            @RequestPart("image") MultipartFile imageFile
//    ) {
//        try {
//            // Convert JSON string to Vehicle object
//            ObjectMapper mapper = new ObjectMapper();
//            Vehicle vehicle = mapper.readValue(vehicleJsonStr, Vehicle.class);
//
//            // Save vehicle with image
//            Vehicle savedVehicle = vehicleService.addVehicle(vehicle, imageFile);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body("Error saving vehicle: " + e.getMessage());
//        }
//    }
//    @Operation(
//            summary = "Add a new vehicle with image upload",
//            description = "Uploads a vehicle along with its image file",
//            responses = {
//                    @ApiResponse(responseCode = "200", description = "Vehicle added successfully"),
//                    @ApiResponse(responseCode = "400", description = "Invalid input")
//            }
//    )
//    public ResponseEntity<?> addVehicle(
//            @Parameter(
//                    description = "Vehicle details as JSON",
//                    required = true,
//                    content = @Content(
//                            schema = @Schema(implementation = Vehicle.class)
//                    )
//            )
//            @RequestPart("vehicle") Vehicle vehicleJson,
//
//            @Parameter(
//                    description = "Vehicle image file",
//                    required = true,
//                    content = @Content(mediaType = "image/jpeg")
//            )
//            @RequestPart("image") MultipartFile imageFile
//    ) throws IOException {
//        try {
//            System.out.println("✅ Vehicle JSON: " + vehicleJson);
//            System.out.println("✅ Image Name: " + imageFile.getOriginalFilename());
//
////            ObjectMapper mapper = new ObjectMapper();
////            Vehicle vehicle = mapper.readValue(vehicleJson, Vehicle.class);
//
//            Vehicle savedVehicle = vehicleService.addVehicle(vehicleJson, imageFile);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error: " + e.getMessage());
//        }
//    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        Vehicle vehicle = vehicleService.getVehicleById(id);
        return ResponseEntity.ok(vehicle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getVehicleImage(@PathVariable Long id) {
        byte[] imageData = vehicleService.getVehicleImage(id);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageData);
    }


}
