package com.ccd.calculator;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Step1ExploreServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void rootHealthCheckReturnsOk() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void apiInfoReturnsServiceAndStudentName() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.service").value("calculator-webservice"))
                .andExpect(jsonPath("$.student").isNotEmpty())
                .andExpect(jsonPath("$.student", allOf(
                        not(containsString("TODO")),
                        not(containsString("<"))
                )));
    }

    @Test
    void baselineAddSubtractMultiplyWork() throws Exception {
        mockMvc.perform(get("/api/add?a=10&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0));

        mockMvc.perform(get("/api/subtract?a=10&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(5.0));

        mockMvc.perform(get("/api/multiply?a=10&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(50.0));
    }
}
