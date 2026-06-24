//package com.project.IRCTC.controller;
//
//
//import com.project.IRCTC.dto.ErrorResponse;
//import com.project.IRCTC.dto.TrainImageDataWithResource;
//import com.project.IRCTC.service.CloudinaryImageService;
//import com.project.IRCTC.service.LocalStorageService;
//import com.project.IRCTC.service.MinioStorageService;
//import com.project.IRCTC.service.TrainImageService;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.Resource;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/trains")
//@RequiredArgsConstructor
//@Tag(name = "Image upload API's", description = "Operations related to image uploads")
//public class imageUploadController {
//
//
//    private final CloudinaryImageService cloudinaryImageService;
//
//    private final TrainImageService trainImageService;
//
//    @PostMapping("/uploadCloudinary")
//    public Map uploadImageCloudinary(@RequestParam("image") MultipartFile file) throws IOException {
//        return this.cloudinaryImageService.upload(file);
//    }
//
//    @PostMapping(value = "/uploadImage/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> uploadTrainImage(@PathVariable Long id, @RequestParam("image") MultipartFile image) throws Exception {
//
//        String contentType = image.getContentType();
//        if (contentType != null &&
//                contentType.toLowerCase().startsWith("image")) {
//            return new ResponseEntity<>(
//                    trainImageService.upload(image, id),
//                    HttpStatus.OK
//            );
//        }
//
//        return new ResponseEntity<>(new ErrorResponse("Image not uploaded", "INVALID_FILE", false), HttpStatus.BAD_REQUEST);
//    }
//
//
//    @GetMapping("/images/{id}")
//    public ResponseEntity<Resource> getImage(@PathVariable Long id) throws Exception {
//
//        TrainImageDataWithResource trainImage = trainImageService.getImage(id);
//
//        return ResponseEntity.ok()
//                .contentType(
//                        MediaType.parseMediaType(
//                                trainImage.fileType()))
//                .body(
//                        trainImage.resource()
//                );
//    }
//}
