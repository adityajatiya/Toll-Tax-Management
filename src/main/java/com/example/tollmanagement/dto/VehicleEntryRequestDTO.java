package com.example.tollmanagement.dto;

import com.example.tollmanagement.model.VehicleType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntryRequestDTO {

    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;

    @NotNull(message = "Vehicle type is required")
    private VehicleType vehicleType;

    @NotBlank(message = "Entry toll booth is required")
    private String entryTollBooth;

    @NotBlank(message = "Exit toll booth is required")
    private String exitTollBooth;

    @NotNull(message = "Distance travelled is required")
    @Min(value = 0, message = "Distance travelled must be positive")
    private Double distanceTravelled;
}

