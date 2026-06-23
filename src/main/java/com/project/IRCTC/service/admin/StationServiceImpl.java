package com.project.IRCTC.service.admin;

import com.project.IRCTC.dto.StationDTO;
import com.project.IRCTC.entity.Station;
import com.project.IRCTC.repository.admin.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StationServiceImpl implements StationService {

    private final StationRepository stationRepository;

    @Override
    public StationDTO createStation(StationDTO stationDTO) {
        if(stationRepository.existsByStationCode(stationDTO.getCode())){
            throw new RuntimeException("Station code already exists");
        }

        Station station = Station.builder()
                .stationCode(stationDTO.getCode())
                .stationName(stationDTO.getName())
                .stationCity(stationDTO.getCity())
                .stationState(stationDTO.getState())
                .build();

        Station savedStation = stationRepository.save(station);

        return stationDTO.builder()
                .id(savedStation.getId())
                .code(savedStation.getStationCode())
                .name(savedStation.getStationName())
                .city(savedStation.getStationCity())
                .state(savedStation.getStationState())
                .build();
    }

    @Override
    public Page<StationDTO> listStations(int page, int size, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Station> stations = stationRepository.findAll(pageable);

        return stations.map(this::convertToDTO);
    }

    @Override
    public void updateStation(StationDTO stationDTO) {
        Station station = stationRepository.findById(stationDTO.getId())
                .orElseThrow(() -> new RuntimeException("Station not found with id: " + stationDTO.getId()));

        station.setStationCode(stationDTO.getCode());
        station.setStationName(stationDTO.getName());
        station.setStationCity(stationDTO.getCity());
        station.setStationState(stationDTO.getState());

        stationRepository.save(station);
    }

    @Override
    public void deleteStation(Long id) {
        Station station = stationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Station not found with id: " + id));

        stationRepository.delete(station);
    }


    private StationDTO convertToDTO(Station station) {
        return StationDTO.builder()
                .id(station.getId())
                .code(station.getStationCode())
                .name(station.getStationName())
                .city(station.getStationCity())
                .state(station.getStationState())
                .build();
    }
}
