package com.example.tollmanagement.dto;

import com.example.tollmanagement.model.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntryDTO {

    private Long id;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private String entryTollBooth;
    private String exitTollBooth;
    private Double distanceTravelled;
    private Double ratePerKm;
    private Double totalToll;
    private LocalDateTime timestamp;
}

