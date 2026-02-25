package com.choma.controller;

import static com.choma.controller.ApolicyController.REST_URL;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.choma.config.ServiceConfig;
import com.choma.controller.ApolicyControllerHappyTest.LocalConfiguration;
import com.choma.domain.PolicyType;
import com.choma.dto.ApolicyPostRequest;
import com.choma.error.RestExceptionHandler;
import com.choma.service.ApolicyService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Tag("unit")
@DisplayName("Test the apolicy controller, unhappy path :( ")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(PER_CLASS)
@WebMvcTest(ApolicyController.class)
@ContextConfiguration(classes = {
        ApolicyController.class, ApolicyService.class, LocalConfiguration.class, ServiceConfig.class,
        RestExceptionHandler.class })
class ApolicyControllerUnhappyTest {

    @Autowired
    protected ObjectMapper mapper;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ApolicyService service;

    @Test
    @Order(1)
    @DisplayName("try to find an apolicy by inexistent id")
    void findApolicyByInexistentIdTest() throws Exception {

        // given
        final var id = 1000L;

        when(service.findApolicyById(id)).thenReturn(Optional.empty());

        // when
        mockMvc.perform(get(REST_URL + "/{id}", id).accept(APPLICATION_JSON))
                .andDo(print())
                // then
                .andExpect(status().isNotFound()) //
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.errors[0]").value("Apolicy with ID '" + id + "' not found"));
    }

    Stream<Arguments> apolicyInvalidData() {
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        return Stream.of(
                Arguments.of(null, policyType, premiumValue, coverageValue, "The 'document' cannot be blank"),
                Arguments.of(document, null, premiumValue, coverageValue, "The 'policyType' cannot be blank"),
                Arguments.of(document, policyType, null, coverageValue, "The 'premiumValue' cannot be null"),
                Arguments.of(document, policyType, BigDecimal.ZERO, coverageValue,
                        "The 'premiumValue' must be greater than zero"),
                Arguments.of(document, policyType, premiumValue, null, "The 'coverageValue' cannot be null"),
                Arguments.of(document, policyType, premiumValue, BigDecimal.ZERO,
                        "The 'coverageValue' must be greater than zero"));
    }

    @Order(2)
    @DisplayName("create an apolicy with invalid data")
    @ParameterizedTest(name = "Test apolicy creation with invalid data: document={0}, policyType={1}, premiumValue={2}, coverageValue={3}")
    @MethodSource("apolicyInvalidData")
    void createApolicyWithInvalidDataTest(
            final String document, final PolicyType policyType,
            final BigDecimal premiumValue, final BigDecimal coverageValue, final String expectedError)
            throws Exception {

        // given
        final var apolicyRequest = new ApolicyPostRequest(
                document,
                Objects.isNull(policyType) ? null : policyType.toString(),
                premiumValue,
                coverageValue);

        final var content = mapper.writeValueAsString(apolicyRequest);

        // when
        mockMvc.perform(post(REST_URL).contentType(APPLICATION_JSON).content(content))
                .andDo(print())
                // then
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors[0]").value(expectedError));
    }

}
