package com.project.IRCTC.service.admin;

import com.project.IRCTC.dto.StationDTO;
import org.springframework.data.domain.Page;

public interface StationService {

    StationDTO createStation(StationDTO stationDTO);

    Page<StationDTO> listStations(int page, int size, String sortBy, String sortDir);

    void updateStation(StationDTO stationDTO);

    void deleteStation(Long id);
}
