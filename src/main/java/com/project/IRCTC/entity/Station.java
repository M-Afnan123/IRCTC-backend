package com.project.IRCTC.entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.LifecycleState;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stationCode;

    private String stationName;

    private String stationCity;

    private String stationState;

    @OneToMany(mappedBy = "sourceStation")
    private List<Train> trainsFromStation;

    @OneToMany(mappedBy = "destinationStation")
    private List<Train> trainsToStation;

    @OneToMany(mappedBy = "station")
    private List<TrainRoute> trainRoutes;



}
