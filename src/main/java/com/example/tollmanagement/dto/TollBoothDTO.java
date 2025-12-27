package com.example.tollmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TollBoothDTO {

    private Long id;

    @NotBlank(message = "Booth code is required")
    private String boothCode;

    @NotBlank(message = "Location name is required")
    private String locationName;

    @NotNull(message = "Lane count is required")
    @Min(value = 1, message = "Lane count must be at least 1")
    private Integer laneCount;
}

