package com.project.IRCTC.service;

import com.project.IRCTC.dto.TrainResponseDTO;
import com.project.IRCTC.entity.Train;
import com.project.IRCTC.repository.TrainRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TrainServiceTest {

    @Mock
    private TrainRepository trainRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private TrainService trainService;

    @Test
    void shouldReturnTrainById(){
        Train train = Train.builder()
                .trainNo("12345")
                .name("Rajdhani Express")
                .coaches(24)
                .build();

        TrainResponseDTO responseDTO =
                TrainResponseDTO.builder()
                        .trainNo("12345")
                        .name("Rajdhani Express")
                        .coaches(24)
                        .build();

        when(trainRepository.findById("12345"))
                .thenReturn(Optional.of(train));

        when(modelMapper.map(
                train,
                TrainResponseDTO.class
        )).thenReturn(responseDTO);

        TrainResponseDTO response =
                trainService.getTrain(2L);

        assertEquals(
                "Rajdhani Express",
                response.getName()
        );
    }

    @Test
    void shouldAddTrain(){

        Train train = Train.builder()
                .trainNo("12345")
                .name("Rajdhani Express")
                .coaches(24)
                .build();

        when(trainRepository.save(train))
                .thenReturn(train);

        Train savedTrain =
                trainRepository.save(train);

        assertEquals(
                "12345",
                savedTrain.getTrainNo()
        );
    }

}
