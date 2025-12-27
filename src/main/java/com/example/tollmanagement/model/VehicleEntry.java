package com.example.tollmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicle_entries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vehicle number is required")
    @Column(nullable = false)
    private String vehicleNumber;

    @NotNull(message = "Vehicle type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType vehicleType;

    @NotBlank(message = "Entry toll booth is required")
    @Column(nullable = false)
    private String entryTollBooth;

    @NotBlank(message = "Exit toll booth is required")
    @Column(nullable = false)
    private String exitTollBooth;

    @NotNull(message = "Distance travelled is required")
    @Min(value = 0, message = "Distance travelled must be positive")
    @Column(nullable = false)
    private Double distanceTravelled;

    @Column(nullable = false)
    private Double ratePerKm;

    @Column(nullable = false)
    private Double totalToll;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;
}

