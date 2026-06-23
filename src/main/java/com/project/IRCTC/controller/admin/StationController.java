package com.project.IRCTC.controller.admin;

import com.project.IRCTC.config.AppConstants;
import com.project.IRCTC.dto.StationDTO;
import com.project.IRCTC.service.admin.StationService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/stations")
@RequiredArgsConstructor
public class StationController {
    private final StationService stationService;

    @PostMapping
    @Operation(summary = "Add Station", description = "Adds new station to the database")
    public ResponseEntity<StationDTO> createStation(@RequestBody @Valid StationDTO stationDTO) {

        StationDTO createdStation = stationService.createStation(stationDTO);

        return new ResponseEntity<>(createdStation, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "List All Stations", description = "Gives the list of all stations in the database")
    public ResponseEntity<Page<StationDTO>>  listStations(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value="size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
            @RequestParam(value ="sortBy", defaultValue = "stationName") String sortBy,
            @RequestParam(value="sortDir", defaultValue = "asc") String sortDir

    ){
        Page<StationDTO> stationDTO = stationService.listStations(page, size, sortBy, sortDir);

        return new ResponseEntity<>(stationDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Station", description = "Use to update station data")
    public ResponseEntity<String> updateStation(@PathVariable Long id, @RequestBody @Valid StationDTO stationDTO) {
        stationDTO.setId(id);
        stationService.updateStation(stationDTO);
        return new ResponseEntity<>("Station Updated Successfully",HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Station", description = "Deletes station from the database using station id")
    public ResponseEntity<String> deleteStation(@PathVariable Long id){
        stationService.deleteStation(id);
        return new ResponseEntity<>("Station Deleted Successfully",HttpStatus.OK);
    }

}


