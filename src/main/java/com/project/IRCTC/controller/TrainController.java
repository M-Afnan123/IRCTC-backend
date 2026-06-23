package com.project.IRCTC.controller;

import com.project.IRCTC.dto.TrainRequestDTO;
import com.project.IRCTC.dto.TrainResponseDTO;
import com.project.IRCTC.entity.Train;
import com.project.IRCTC.service.EmailService;
import com.project.IRCTC.service.ExcelService;
import com.project.IRCTC.service.TrainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/trains")
@RequiredArgsConstructor
@Tag(name = "Train API's", description = "Operation related to trains")
public class TrainController {

        private final TrainService trainService;
        private final ExcelService excelService;
        private final EmailService emailService;

        @GetMapping()
        @Operation(summary = "Get all Trains", description = "Returns paginated list of trains")
        public ResponseEntity<Page<TrainResponseDTO>> getAllTrains(

                @RequestParam(defaultValue = "0")
                int page,

                @RequestParam(defaultValue = "5")
                int size,

                @RequestParam(defaultValue = "trainNo")
                String sortBy,

                @RequestParam(defaultValue = "asc")
                String direction
        ){
            Sort sort = direction.equalsIgnoreCase("desc")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();

            Pageable pageable = PageRequest.of(page, size, sort);
            return ResponseEntity.ok(trainService.getAllTrains(pageable));
        }

        @PostMapping("/bulk")
        @Operation(summary = "Add more than one train record at a time")
        public ResponseEntity<List<TrainResponseDTO>> addTrainBulk( @RequestBody List<@Valid TrainRequestDTO> train){
            return new ResponseEntity<>(trainService.addTrainBulk(train), HttpStatus.CREATED);
        }

        @PostMapping
        @Operation(summary = "Add single Train record")
        public ResponseEntity<TrainResponseDTO> addTrain(@Valid @RequestBody TrainRequestDTO train){
        return new ResponseEntity<>(trainService.addTrain(train), HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        @Operation(summary = "Get train record by train ID")
        public ResponseEntity<TrainResponseDTO> getTrainByID( @Parameter(
                description = "Train ID",
                example = "1"
        ) @PathVariable  Long id){
            return ResponseEntity.ok(trainService.getTrain(id));
        }

        @DeleteMapping("/{id}")
        @Operation(summary = "Delete train record by train number")
        public ResponseEntity<String> deleteTrain(@PathVariable long id){
            trainService.deleteTrain(id);
            return ResponseEntity.ok("Deletion successfull!");
        }

        @GetMapping("/excel")
        @Operation(summary = "Download report in the excel file")
        public ResponseEntity<InputStreamResource> downloadExcel() throws IOException {
            ByteArrayInputStream excelFile = excelService.generateExcel();
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=trains.xlsx");
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(
                            MediaType.APPLICATION_OCTET_STREAM
                    )
                    .body(
                            new InputStreamResource(excelFile)
                    );
        }

    @GetMapping("/excel/send")
    @Operation(summary = "Send the excel file to the email")
    public ResponseEntity<String>
    sendExcelEmail(
            @RequestParam String email
    ) throws Exception {

        byte[] excelData =
                excelService.generateExcelBytes();

        emailService.sendExcelMail(
                email,
                excelData
        );

        return ResponseEntity.ok(
                "Excel sent successfully!"
        );
    }

}
