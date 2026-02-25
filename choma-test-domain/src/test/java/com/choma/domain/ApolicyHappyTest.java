package com.choma.domain;

import static com.jparams.verifier.tostring.NameStyle.SIMPLE_NAME;
import static nl.jqno.equalsverifier.Warning.NONFINAL_FIELDS;
import static nl.jqno.equalsverifier.Warning.REFERENCE_EQUALITY;
import static nl.jqno.equalsverifier.Warning.STRICT_INHERITANCE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import com.jparams.verifier.tostring.ToStringVerifier;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import nl.jqno.equalsverifier.EqualsVerifier;

@Tag("unit")
@DisplayName("Test the apolicy entity, happy Path :)")
@TestInstance(PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApolicyHappyTest {

    @Test
    @Order(1)
    @DisplayName("Test the equals And HashCode Contract")
    void tryEqualsAndHashCodeContractTest() {
        EqualsVerifier.forClass(Apolicy.class)
                .suppress(NONFINAL_FIELDS, STRICT_INHERITANCE, REFERENCE_EQUALITY)
                .withIgnoredAnnotations(Entity.class, Id.class, Column.class, Table.class, GeneratedValue.class)
                .withOnlyTheseFields("id") //
                .verify();
    }

    @Test
    @Order(2)
    @DisplayName("Test the toString method")
    void tryToStringTest() {
        ToStringVerifier.forClass(Apolicy.class)
                .withClassName(SIMPLE_NAME)
                .withIgnoredFields("createdAt", "updatedAt", "version")
                .withFailOnExcludedFields(false)
                .verify();
    }

    @Test
    @Order(3)
    @DisplayName("Test Apolicy creation with valid data")
    void apolicyCreationTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");

        // when
        final var apolicy = assertDoesNotThrow(() -> new Apolicy(document, policyType, premiumValue, coverageValue));

        // then
        assertThat(apolicy)
                .returns(document, Apolicy::getDocument)
                .returns(policyType, Apolicy::getPolicyType)
                .returns(premiumValue, Apolicy::getPremiumValue)
                .returns(coverageValue, Apolicy::getCoverageValue)
                .extracting(Apolicy::getCreatedAt)
                .satisfies(createAt -> assertThat(createAt)
                        .isNotNull()
                        .isCloseTo(LocalDateTime.now(), within(10, ChronoUnit.SECONDS)));
    }

    @Test
    @Order(4)
    @DisplayName("Test Apolicy update with valid data")
    void apolicyUpdateTest() {
        // given
        final var document = "12345678900";
        final var policyType = PolicyType.AUTO;
        final var premiumValue = new BigDecimal("100.00");
        final var coverageValue = new BigDecimal("105.00");
        final var newCoverageValue = new BigDecimal("106.00");

        // when
        final var apolicy = assertDoesNotThrow(() -> new Apolicy(document, policyType, premiumValue, coverageValue));

        apolicy.setCoverageValue(newCoverageValue);
        apolicy.onUpdate();

        // then
        assertThat(apolicy)
                .returns(document, Apolicy::getDocument)
                .returns(policyType, Apolicy::getPolicyType)
                .returns(premiumValue, Apolicy::getPremiumValue)
                .returns(newCoverageValue, Apolicy::getCoverageValue)
                .extracting(Apolicy::getUpdatedAt)
                .satisfies(updatedAt -> assertThat(updatedAt)
                        .isNotNull()
                        .isCloseTo(LocalDateTime.now(), within(10, ChronoUnit.SECONDS)));
    }
}
