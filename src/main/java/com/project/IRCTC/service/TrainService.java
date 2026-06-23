package com.project.IRCTC.service;

import com.project.IRCTC.dto.TrainRequestDTO;
import com.project.IRCTC.dto.TrainResponseDTO;
import com.project.IRCTC.entity.Train;
import com.project.IRCTC.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;


@Service
@RequiredArgsConstructor
public class TrainService {

    private final TrainRepository trainRepository;
    private final ModelMapper modelMapper;


    public List<TrainResponseDTO> addTrainBulk(List<TrainRequestDTO> trainDtos){

        List<Train> trains = trainDtos.stream()
                .map(dto ->
                        modelMapper.map(
                                dto,
                                Train.class
                        ))
                .toList();

        List<Train> savedTrains =
                trainRepository.saveAll(trains);

        return savedTrains.stream()
                .map(train ->
                        modelMapper.map(
                                train,
                                TrainResponseDTO.class
                        ))
                .toList();
    }

    public TrainResponseDTO addTrain(TrainRequestDTO train){
        Train trains = modelMapper.map(train, Train.class);
        return modelMapper.map(trainRepository.save(trains), TrainResponseDTO.class);
    }

//    public Page<TrainResponseDTO> getAllTrains(Pageable pageable){
//        Page<Train> trainPage =  trainRepository.findAll(pageable);
//        return trainPage.map(train ->
//                modelMapper.map(
//                        train,
//                        TrainResponseDTO.class
//                ));
//    }

    public Page<TrainResponseDTO> getAllTrains(Pageable pageable){
        Page<Train> trainpage = trainRepository.findAll(pageable);
        return trainpage.map(train -> modelMapper.map(train, TrainResponseDTO.class));
    }

    public TrainResponseDTO getTrain(Long id){
         Train train = trainRepository.findById(id).orElseThrow(() -> new NoSuchElementException("with train id : " + id));
         return modelMapper.map(train, TrainResponseDTO.class);
    }

    public void deleteTrain(Long id){
        Train train = trainRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Train not found with train id : "+ id));
        trainRepository.delete(train);
    }

//    -----------can use this method also
//    public void deleteTrain(String trainNo){
//        trainList.removeIf(train ->
//                train.getTrainNo().equals(trainNo));
//    }

}
