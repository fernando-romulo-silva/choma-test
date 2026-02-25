package com.choma.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import com.choma.domain.Apolicy;
import com.choma.domain.ApolicyRepository;
import com.choma.infra.exception.ApolicyCreationException;

@Tag("unit")
@DisplayName("Test the apolicy service, unhappy Path :(")
@TestInstance(PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApolicyServiceUnhappyPathTest {

    ApolicyRepository apolicyRepository;

    ApolicyService apolicyService;

    @BeforeEach
    void beforeEach() {
        apolicyRepository = mock(ApolicyRepository.class);
        apolicyService = new ApolicyService(apolicyRepository);
    }

    @Test
    @Order(1)
    @DisplayName("Test creating an Apolicy with null input")
    void createApolicyTest() {
        // given
        final var apolicyInput = (Apolicy) null;

        // when
        final var exception = assertThrows(
                ApolicyCreationException.class, () -> apolicyService.createApolicy(apolicyInput));

        // then
        assertThat(exception)
                .isInstanceOf(ApolicyCreationException.class)
                .hasMessage("Creating apolicy cannot be null");
    }

    @Test
    @Order(2)
    @DisplayName("Test creating an Apolicy with existing document and policy type")
    void createApolicyWithExistingDocumentAndPolicyTypeTest() {
        // given
        final var document = "12345678900";
        final var policyType = com.choma.domain.PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        final var apolicyInput = new Apolicy(document, policyType, premiumValue, coverageValue);
        final var existingApolicy = new Apolicy(document, policyType, premiumValue, coverageValue);

        when(apolicyRepository.findByDocumentAndPolicyType(document, policyType))
                .thenReturn(List.of(existingApolicy));

        // when
        final var exception = assertThrows(
                ApolicyCreationException.class, () -> apolicyService.createApolicy(apolicyInput));

        // then
        assertThat(exception)
                .isInstanceOf(ApolicyCreationException.class)
                .hasMessage("Apolicy with document %s and policy type %s already exists"
                        .formatted(document, policyType));
    }

    @Test
    @Order(3)
    @DisplayName("Test retrieving an Apolicy with null ID")
    void getApolicyByIdWithNullIdTest() {
        // given
        final var idNull = (Long) null;

        // when
        final var result = assertDoesNotThrow(() -> apolicyService.findApolicyById(idNull));

        // then
        assertThat(result).isEmpty();
    }

    @Test
    @Order(4)
    @DisplayName("Test retrieving an Apolicy with non-existent ID")
    void getApolicyByIdWithNotExistIdTest() {
        // given
        final var id = 999L;

        when(apolicyRepository.findById(id)).thenReturn(Optional.empty());

        // when
        final var result = assertDoesNotThrow(() -> apolicyService.findApolicyById(id));

        // then
        assertThat(result).isEmpty();
    }
}
