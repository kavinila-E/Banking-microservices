package com.banking.account.controller;

import com.banking.account.entity.Account;
import com.banking.account.service.AccountService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService service;

    private final Account account = new Account(1L, "John Doe", "INR", new BigDecimal("5000.00"));

    @Test
    void testCreateAccount() throws Exception {
        Mockito.when(service.create(any(Account.class))).thenReturn(account);

        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"John Doe\",\"balance\":5000.00}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.balance").value(5000.00));
    }

    @Test
    void testGetAllAccounts() throws Exception {
        Mockito.when(service.all()).thenReturn(List.of(account));

        mockMvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[0].balance").value(5000.00));
    }

    @Test
    void testGetAccountById() throws Exception {
        Mockito.when(service.get(1L)).thenReturn(account);

        mockMvc.perform(get("/accounts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(5000.00));
    }

    @Test
    void testGetAccountBalance() throws Exception {
        Mockito.when(service.get(1L)).thenReturn(account);

        mockMvc.perform(get("/accounts/1/balance"))
                .andExpect(status().isOk())
                .andExpect(content().string("5000.00"));
    }

    @Test
    void testGetAccountBalance_NotFound() throws Exception {
        Mockito.when(service.get(99L)).thenReturn(null);

        mockMvc.perform(get("/accounts/99/balance"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateBalance() throws Exception {
        Mockito.when(service.updateBalance(eq(1L), any(BigDecimal.class)))
                .thenReturn(new Account(1L, "John Doe", "INR", new BigDecimal("5000.00")));

        mockMvc.perform(put("/accounts/1/balance")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("7000.00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(7000.00));
    }

    @Test
    void testUpdateBalance_NotFound() throws Exception {
        Mockito.when(service.updateBalance(eq(99L), any(BigDecimal.class))).thenReturn(null);

        mockMvc.perform(put("/accounts/99/balance")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("1000.00"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteAccount() throws Exception {
        mockMvc.perform(delete("/accounts/1"))
                .andExpect(status().isNoContent());

        Mockito.verify(service, Mockito.times(1)).delete(1L);
    }
}
