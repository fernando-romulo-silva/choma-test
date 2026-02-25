package com.choma.dto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

import java.math.BigDecimal;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

@Tag("unit")
@DisplayName("Test the ApolicyPostRequest dto, happy Path :)")
@TestInstance(PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApolicyPostRequestHappyPathTest {

    ValidatorFactory validatorFactory;
    Validator validator;

    @BeforeAll
    void beforeAll() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    void affterAll() {
        validatorFactory.close();
    }

    @Test
    @Order(1)
    @DisplayName("Test ApolicyPostRequest dto creation with valid data")
    void apolicyCreationTest() {
        // given
        final var document = "12345678900";
        final var policyType = "AUTO";
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        final var apolicy = new ApolicyPostRequest(document, policyType, premiumValue, coverageValue);

        // when
        final var violations = assertDoesNotThrow(() -> validator.validate(apolicy));

        // then
        assertThat(violations).isEmpty();

        assertThat(apolicy)
                .returns(document,
                        ApolicyPostRequest::document)
                .returns(policyType, ApolicyPostRequest::policyType)
                .returns(premiumValue, ApolicyPostRequest::premiumValue)
                .returns(coverageValue, ApolicyPostRequest::coverageValue);
    }
}
