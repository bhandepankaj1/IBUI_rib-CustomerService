package com.icici.spring.retcustmod.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.icici.spring.config.CardLimitProperties;
import com.icici.spring.config.SecurityConfig;
import com.icici.spring.controller.BankAccountCustomerServiceController;
import com.icici.spring.retcustmod.dto.RetCustModRequest;
import com.icici.spring.retcustmod.dto.RetCustModResponse;
import com.icici.spring.retcustmod.service.IRetCustModService;
import com.icici.spring.service.ICardLimitService;
import com.icici.spring.service.RedisServiceProxy;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BankAccountCustomerServiceController.class)
@Import(SecurityConfig.class)
@TestPropertySource(properties = "sessionCheck=false")
class RetCustModControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ICardLimitService cardLimitService;

    @MockBean
    private IRetCustModService retCustModService;

    @MockBean
    private RedisServiceProxy redisServiceProxy;

    @MockBean
    private CardLimitProperties cardLimitProperties;

    private final ObjectMapper mapper = new ObjectMapper();

    private static final String URL = "/customerservice/bankaccounts/retCustMod";

    // ==================== Valid Requests ====================

    @Test
    void retCustMod_validRequestWithEmailAndPhone_returns200() throws Exception {
        RetCustModResponse mockResponse = buildMockResponse("1210", "FI_RETCUSTMOD", "000");
        when(retCustModService.retCustMod(any(), any(), any())).thenReturn(mockResponse);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("apikey", "testApiKey")
                        .content(mapper.writeValueAsString(buildValidRequest())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.MessageType").value("1210"))
                .andExpect(jsonPath("$.ProcCode").value("FI_RETCUSTMOD"))
                .andExpect(jsonPath("$.ActCode").value("000"));
    }

    @Test
    void retCustMod_validRequestEmailOnly_returns200() throws Exception {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("user123");
        req.setCustId(558228124L);
        req.setEmail("test@example.com");
        req.setPrefFlag("Y");

        RetCustModResponse mockResponse = buildMockResponse("1210", "FI_RETCUSTMOD", "000");
        when(retCustModService.retCustMod(any(), any(), any())).thenReturn(mockResponse);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ProcCode").value("FI_RETCUSTMOD"));
    }

    @Test
    void retCustMod_validRequestPhoneOnly_returns200() throws Exception {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("user123");
        req.setCustId(558228124L);
        req.setPhoneNumCountryCode(91L);
        req.setPhoneNumLocalCode(9619182060L);

        RetCustModResponse mockResponse = buildMockResponse("1210", "FI_RETCUSTMOD", "000");
        when(retCustModService.retCustMod(any(), any(), any())).thenReturn(mockResponse);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    // ==================== Validation Failures ====================

    @Test
    void retCustMod_missingUserId_returns400() throws Exception {
        RetCustModRequest req = new RetCustModRequest();
        req.setCustId(558228124L);
        req.setEmail("test@example.com");

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void retCustMod_missingCustId_returns400() throws Exception {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("user123");
        req.setEmail("test@example.com");

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void retCustMod_blankUserId_returns400() throws Exception {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("   ");
        req.setCustId(558228124L);
        req.setEmail("test@example.com");

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void retCustMod_emptyBody_returns400() throws Exception {
        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    // ==================== Content Type ====================

    @Test
    void retCustMod_wrongContentType_returns415() throws Exception {
        mockMvc.perform(post(URL)
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("plain text"))
                .andExpect(status().isUnsupportedMediaType());
    }

    // ==================== Helpers ====================

    private RetCustModRequest buildValidRequest() {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("user123");
        req.setCustId(558228124L);
        req.setEmail("DIN@YAHOO.COM");
        req.setPrefFlag("Y");
        req.setPhoneNumCountryCode(91L);
        req.setPhoneNumLocalCode(9619182060L);
        return req;
    }

    private RetCustModResponse buildMockResponse(String messageType, String procCode, String actCode) {
        RetCustModResponse res = new RetCustModResponse();
        res.setMessageType(messageType);
        res.setProcCode(procCode);
        res.setActCode(actCode);
        return res;
    }
}
