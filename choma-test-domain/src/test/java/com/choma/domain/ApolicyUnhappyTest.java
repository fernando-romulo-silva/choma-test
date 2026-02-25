package com.choma.domain;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@Tag("unit")
@DisplayName("Test the apolicy entity, unhappy Path :(")
@TestInstance(PER_CLASS)
@TestMethodOrder(OrderAnnotation.class)
class ApolicyUnhappyTest {

    Stream<Arguments> apolicyInvalidData() {
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        return Stream.of(
                Arguments.of(null, policyType, premiumValue, coverageValue),
                Arguments.of(document, null, premiumValue, coverageValue),
                Arguments.of(document, policyType, null, coverageValue),
                Arguments.of(document, policyType, BigDecimal.ZERO, coverageValue),
                Arguments.of(document, policyType, premiumValue, null),
                Arguments.of(document, policyType, premiumValue, BigDecimal.ZERO));
    }

    @Order(1)
    @DisplayName("Test the apolicy creation with invalid values")
    @ParameterizedTest(name = "Test apolicy creation with invalid data: document={0}, policyType={1}, premiumValue={2}, coverageValue={3}")
    @MethodSource("apolicyInvalidData")
    void createInvalidApolicyTest(
            // given
            final String document,
            final PolicyType policyType,
            final BigDecimal premiumValue,
            final BigDecimal coverageValue) {

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new Apolicy(document, policyType, premiumValue, coverageValue));
    }

    @Test
    @Order(2)
    @DisplayName("Test the apolicy creation with coverage less than premium")
    void createApolicyWithCoverageLessThanPremiumTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("90.00");

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new Apolicy(document, policyType, premiumValue, coverageValue));
    }

    @Test
    @Order(3)
    @DisplayName("Test the apolicy creation with coverage equal to premium")
    void createApolicyWithCoverageEqualToPremiumTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("100.00");

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new Apolicy(document, policyType, premiumValue, coverageValue));
    }
}
