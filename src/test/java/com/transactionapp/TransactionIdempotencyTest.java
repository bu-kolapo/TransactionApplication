package com.transactionapp;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static net.bytebuddy.matcher.ElementMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;


@SpringBootTest
@AutoConfigureMockMvc
public class TransactionIdempotencyTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testTransferIsIdempotent() throws Exception {
        // Generate the same idempotency key for both requests
        String idempotencyKey = UUID.randomUUID().toString();

        String jsonRequest = """
        {
          "sourceAccount": "10001",
          "destinationAccount": "20001",
          "amount": 100000,
          "idempotencyKey": "%s"
        }
        """.formatted(idempotencyKey);

        // 🔹 First transfer request (should create new transaction)
        String firstResponse = mockMvc.perform(post("/api/v1/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("TRANSFER"))
                .andExpect(jsonPath("$.transactionId").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Extract the transactionId from the first response
        String firstTransactionId = objectMapper.readTree(firstResponse).get("transactionId").asText();

        // 🔹 Second transfer request (same idempotency key)
        String secondResponse = mockMvc.perform(post("/api/v1/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("TRANSFER"))
                .andExpect(jsonPath("$.transactionId").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String secondTransactionId = objectMapper.readTree(secondResponse).get("transactionId").asText();

        // ✅ Verify that both responses have the SAME transactionId (idempotent)
        org.assertj.core.api.Assertions.assertThat(firstTransactionId)
                .as("Transaction ID should be same for same idempotency key")
                .isEqualTo(secondTransactionId);
    }

    @Test
    void testDifferentIdempotencyKeysCreateDifferentTransactions() throws Exception {
        String json1 = """
        {
          "sourceAccount": "10001",
          "destinationAccount": "20001",
          "amount": 50000,
          "idempotencyKey": "%s"
        }
        """.formatted(UUID.randomUUID());

        String json2 = """
        {
          "sourceAccount": "10001",
          "destinationAccount": "20001",
          "amount": 50000,
          "idempotencyKey": "%s"
        }
        """.formatted(UUID.randomUUID());

        String firstResponse = mockMvc.perform(post("/api/v1/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json1))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String secondResponse = mockMvc.perform(post("/api/v1/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json2))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String txnId1 = objectMapper.readTree(firstResponse).get("transactionId").asText();
        String txnId2 = objectMapper.readTree(secondResponse).get("transactionId").asText();

        // ✅ They should NOT be the same
        org.assertj.core.api.Assertions.assertThat(txnId1)
                .as("Different idempotency keys should produce different transaction IDs")
                .isNotEqualTo(txnId2);
    }
}
