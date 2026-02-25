package com.choma.dto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

@Tag("unit")
@DisplayName("Test the image type entity, unhappy path :( ")
@TestInstance(PER_CLASS)
@TestMethodOrder(OrderAnnotation.class)
class ApolicyPostRequestUnhappyPathTest {

    ValidatorFactory validatorFactory;
    Validator validator;

    @BeforeAll
    void beforeAll() {
        final var messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages");
        messageSource.setDefaultEncoding("UTF-8");

        validatorFactory = Validation.buildDefaultValidatorFactory();

        validator = validatorFactory.getValidator();
    }

    @AfterAll
    void affterAll() {
        validatorFactory.close();
    }

    Stream<Arguments> apolicyInvalidData() {
        final var document = "12345678900";
        final var policyType = "AUTO";
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        return Stream.of(
                Arguments.of(null, policyType, premiumValue, coverageValue, "The 'document' cannot be blank"),
                Arguments.of(document, null, premiumValue, coverageValue, "The 'policyType' cannot be blank"),
                Arguments.of(document, policyType, null, coverageValue, "The 'premiumValue' cannot be null"),
                Arguments.of(document, policyType, BigDecimal.ZERO, coverageValue,
                        "The 'premiumValue' must be greater than zero"),
                Arguments.of(document, policyType, premiumValue, null, "The 'coverageValue' cannot be null"),
                Arguments.of(document, policyType, premiumValue, BigDecimal.TWO,
                        "Coverage value cannot be equal or less than premium value"));
    }

    @Order(1)
    @DisplayName("Test the apolicy creation with invalid values")
    @ParameterizedTest(name = "Test apolicy creation with invalid data: document={0}, policyType={1}, premiumValue={2}, coverageValue={3}")
    @MethodSource("apolicyInvalidData")
    void createInvalidApolicyTest(
            // given
            final String document,
            final String policyType,
            final BigDecimal premiumValue,
            final BigDecimal coverageValue,
            final String expectedMessage) {

        // when
        final var violations = assertDoesNotThrow(
                () -> validator.validate(new ApolicyPostRequest(document, policyType, premiumValue, coverageValue)));

        // then
        assertThat(violations)
                .isNotEmpty()
                .extracting(ConstraintViolation::getMessage)
                .containsExactlyInAnyOrder(expectedMessage);
    }
}
