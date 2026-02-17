package com.capgemini.expensetracker;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; // for get(), post(), etc.
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;   // for status(), content(), jsonPath()

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@WebMvcTest(ExpenseController.class)
public class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExpenseService expenseService;

    @Autowired
    private ObjectMapper objectMapper; // fix LocalDate serialization

    @Test
    void testAddExpenseSuccess() throws Exception {
        Expense expense = new Expense("Food", 12.5, LocalDate.of(2026, 2, 17));

        mockMvc.perform(post("/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(expense)))
                .andExpect(status().isOk())
                .andExpect(content().string("Successfully added expense."));
    }
}

