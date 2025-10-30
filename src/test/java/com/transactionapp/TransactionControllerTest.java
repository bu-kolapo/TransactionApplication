package com.transactionapp;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @Test
    void testDoTransfer() throws Exception {
        String json = """
        {
          "sourceAccount": "10001",
          "destinationAccount": "20001",
          "amount": 200000
        }
        """;

        mockMvc.perform(post("/api/v1/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("TRANSFER"))
                .andExpect(jsonPath("$.accountNumber").value("10001"))
                .andExpect(jsonPath("$.discountApplied").exists());
    }


    // ✅ Test for buyAirtime API
    @Test
    void testBuyAirtime() throws Exception {
        String json = """
        {
          "sourceAccount": "10001",
          "networkProvider": "MTN",
          "amount": 1000,
          "phoneNumber": "08031234567"
        }
        """;

        mockMvc.perform(post("/api/v1/airtime")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("AIRTIME"))
                .andExpect(jsonPath("$.accountNumber").value("10001"))
                .andExpect(jsonPath("$.discountApplied").value(0.0)); // no discount on airtime
    }
}
