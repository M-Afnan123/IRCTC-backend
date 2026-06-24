package com.project.IRCTC.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import com.cloudinary.*;
import org.springframework.context.annotation.Configuration;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class ProjectConfig {

    @Bean
    public Cloudinary getCloudinary(){

        Map map = new HashMap(0);
        map.put("cloud_name", "dffeu9vbg");
        map.put("api_key", "551972128923567");
        map.put("api_secret", "qjmUi58DvBVcqPrvIjZ-IrugQcE");
        map.put("secure", true);

        return new Cloudinary(map);

    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
////
////    @Value("${minio.url}")
////    private String url;
////
////    @Value("${minio.access-key}")
////    private String accessKey;
////
////    @Value("${minio.secret-key}")
////    private String secretKey;
//
////    @Bean
////    public MinioClient minioClient() {
////
////        return MinioClient.builder()
////
////                .endpoint(url)
////
////                .credentials(
////                        accessKey,
////                        secretKey
////                )
////
////                .build();
////    }
//
}
