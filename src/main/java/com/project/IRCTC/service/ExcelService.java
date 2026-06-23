package com.project.IRCTC.service;

import com.project.IRCTC.entity.Train;
import com.project.IRCTC.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExcelService {

    private final TrainRepository trainRepository;

    public ByteArrayInputStream generateExcel() throws IOException {
        List<Train> trains = trainRepository.findAll();

        XSSFWorkbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Trains");
        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("Train Number");
        headerRow.createCell(1).setCellValue("Train Name");
        headerRow.createCell(2).setCellValue("Coaches");

        int rowNum = 1;

        for (Train train: trains){
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(train.getTrainNo());
            row.createCell(1).setCellValue(train.getName());
            row.createCell(2).setCellValue(train.getCoaches());
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        workbook.write(output);
        workbook.close();

        return new ByteArrayInputStream(output.toByteArray());

    }

    public byte[] generateExcelBytes()
            throws IOException {

        ByteArrayInputStream inputStream =
                generateExcel();

        return inputStream.readAllBytes();
    }
}
