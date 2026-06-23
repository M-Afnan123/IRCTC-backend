package com.project.IRCTC.dto;

import com.project.IRCTC.annotation.ValidCoach;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainRequestDTO {

    private Long id;

    @NotNull(message = "Train no cannot be null")
    @Pattern(
            regexp = "^\\d{5}$",
            message = "Train no must contain exactly five digits"
    )
    private String trainNo;

    @Size(
            min = 5,
            max = 30,
            message = "Train name length should be between 5-30 characters"
    )
    private String name;

    @NotNull(message = "Coaches cannot be null")
    @ValidCoach
    private int coaches;
}
