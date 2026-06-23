package com.project.IRCTC.controller;

import com.project.IRCTC.service.EmailService;
import com.project.IRCTC.service.ExcelService;
import com.project.IRCTC.service.TrainService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TrainController.class)
public class TrainControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ExcelService excelService;

    @MockitoBean
    private EmailService emailService;

    @MockitoBean
    private TrainService trainService;

    @Test
    void shouldReturn200() throws Exception {

        mockMvc.perform(
                get("/trains/list")
        ).andExpect(
                status().isOk()
        );
    }
}
