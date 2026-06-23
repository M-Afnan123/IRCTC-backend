package com.project.IRCTC.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainResponseDTO {

    private Long id;

    private String trainNo;

    private String name;

    private int coaches;
}
