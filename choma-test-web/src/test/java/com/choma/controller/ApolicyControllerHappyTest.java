package com.choma.controller;

import static com.choma.controller.ApolicyController.REST_URL;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import com.choma.config.ServiceConfig;
import com.choma.controller.ApolicyControllerHappyTest.LocalConfiguration;
import com.choma.domain.Apolicy;
import com.choma.domain.PolicyType;
import com.choma.service.ApolicyService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Tag("unit")
@DisplayName("Test the apolicy controller, happy path :D ")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(PER_CLASS)
@WebMvcTest(ApolicyController.class)
@ContextConfiguration(classes = {
        ApolicyController.class, ApolicyService.class, LocalConfiguration.class, ServiceConfig.class })
class ApolicyControllerHappyTest {

    @Autowired
    protected ObjectMapper mapper;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ApolicyService service;

    @Test
    @Order(1)
    @DisplayName("find an apolicy by id")
    void findApolicyByIdTest() throws Exception {

        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");
        final var id = 1000L;

        final var apolicy = new Apolicy(document, policyType, premiumValue, coverageValue);
        ReflectionTestUtils.setField(apolicy, "id", id);

        when(service.findApolicyById(id)).thenReturn(Optional.of(apolicy));

        // when
        mockMvc.perform(get(REST_URL + "/{id}", id).accept(APPLICATION_JSON))
                .andDo(print())
                // then
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.document").value(document));
    }

    @Test
    @Order(2)
    @DisplayName("create an apolicy")
    void createApolicyTest() throws Exception {

        // given
        final var id = 1000L;
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        final var apolicyInput = new Apolicy(document, policyType, premiumValue, coverageValue);
        final var apolicyOutput = new Apolicy(document, policyType, premiumValue, coverageValue);
        ReflectionTestUtils.setField(apolicyOutput, "id", id);

        final var content = mapper.writeValueAsString(apolicyInput);

        when(service.createApolicy(apolicyInput)).thenReturn(apolicyOutput);

        // when
        mockMvc.perform(post(REST_URL).contentType(APPLICATION_JSON).content(content))
                .andDo(print())
                // then
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", REST_URL + "/" + id));
    }

    @TestConfiguration
    static class LocalConfiguration {

    }
}
