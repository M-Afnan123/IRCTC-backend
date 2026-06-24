package com.project.IRCTC.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Train{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trainNo;

    private String name;

    private int coaches;

//    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "train_image_id")
//    private TrainImage trainImage;

    @ManyToOne
    @JoinColumn(name = "sourceStation_id")
    private Station sourceStation;

    @ManyToOne
    @JoinColumn(name = "destinationStation_id")
    private Station destinationStation;

    @OneToMany(mappedBy = "train")
    private List<TrainRoute> trainRoutes;

    @OneToMany(mappedBy = "train")
    private List<TrainSchedule> trainSchedules;



}
