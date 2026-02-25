package com.choma.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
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
import org.springframework.test.util.ReflectionTestUtils;

import com.choma.domain.Apolicy;
import com.choma.domain.ApolicyRepository;
import com.choma.domain.PolicyType;

@Tag("unit")
@DisplayName("Test the apolicy service, happy Path :)")
@TestInstance(PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApolicyServiceHappyPathTest {

    ApolicyRepository apolicyRepository;

    ApolicyService apolicyService;

    @BeforeEach
    void beforeEach() {
        apolicyRepository = mock(ApolicyRepository.class);
        apolicyService = new ApolicyService(apolicyRepository);
    }

    @Test
    @Order(1)
    @DisplayName("Test creating an Apolicy")
    void createApolicyTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");
        final var id = 1000L;

        final var apolicyInput = new Apolicy(document, policyType, premiumValue, coverageValue);
        final var apolicyOutput = new Apolicy(document, policyType, premiumValue, coverageValue);
        ReflectionTestUtils.setField(apolicyOutput, "id", id);

        when(apolicyRepository.findByDocumentAndPolicyType(document, policyType)).thenReturn(List.of());
        when(apolicyRepository.save(apolicyInput)).thenReturn(apolicyOutput);

        // when
        final var result = assertDoesNotThrow(() -> apolicyService.createApolicy(apolicyInput));

        // then
        assertThat(result)
                .isNotNull()
                .extracting(Apolicy::getId,
                        Apolicy::getDocument,
                        Apolicy::getPolicyType,
                        Apolicy::getPremiumValue,
                        Apolicy::getCoverageValue)
                .containsExactly(id, document, policyType, premiumValue, coverageValue);
    }

    @Test
    @Order(2)
    @DisplayName("Test retrieving an Apolicy by ID")
    void getApolicyByIdTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");
        final var id = 1000L;

        // when
        final var apolicy = new Apolicy(document, policyType, premiumValue, coverageValue);
        ReflectionTestUtils.setField(apolicy, "id", id);

        when(apolicyRepository.findById(id)).thenReturn(Optional.of(apolicy));

        final var result = assertDoesNotThrow(() -> apolicyService.findApolicyById(id));

        // then
        assertThat(result)
                .isPresent()
                .get()
                .extracting(Apolicy::getId,
                        Apolicy::getDocument,
                        Apolicy::getPolicyType,
                        Apolicy::getPremiumValue,
                        Apolicy::getCoverageValue)
                .containsExactly(id, document, policyType, premiumValue, coverageValue);
    }
}
