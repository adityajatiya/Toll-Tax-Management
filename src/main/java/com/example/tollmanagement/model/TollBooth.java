package com.example.tollmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "toll_booths", uniqueConstraints = {
    @UniqueConstraint(columnNames = "boothCode")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TollBooth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Booth code is required")
    @Column(unique = true, nullable = false)
    private String boothCode;

    @NotBlank(message = "Location name is required")
    @Column(nullable = false)
    private String locationName;

    @NotNull(message = "Lane count is required")
    @Min(value = 1, message = "Lane count must be at least 1")
    @Column(nullable = false)
    private Integer laneCount;
}

