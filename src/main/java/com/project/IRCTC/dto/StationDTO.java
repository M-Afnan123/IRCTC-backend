package com.project.IRCTC.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StationDTO {
    private Long id;

    @NotBlank(message = "Station code is required")
    @Size(min = 3, max = 10, message = "Size must be between 3-10 characters")
    private String code;

    private String name;

    private String city;

    private String state;
}
