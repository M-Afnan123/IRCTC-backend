//package com.project.IRCTC.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class TrainImage {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String fileName;
//    private String fileType;
//    private long size;
//    private LocalDateTime uploadTime = LocalDateTime.now();
//    private String objectName;
//
//    @OneToOne(mappedBy = "trainImage")
//    private Train train;
//}
