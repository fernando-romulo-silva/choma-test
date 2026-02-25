package com.choma.domain;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

import org.apache.commons.lang3.ObjectUtils;

import com.choma.infra.exception.ApolicyCreationException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;

@Getter
@Entity
@Table(name = "INSURANCE_POLICY")
public class Apolicy {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "POLICY_ID", nullable = false)
    private Long id;

    @Column(name = "DOCUMENT", nullable = false)
    private String document;

    @Enumerated(EnumType.STRING)
    @Column(name = "POLICY_TYPE", nullable = false)
    private PolicyType policyType;

    @Column(name = "PREMIUM_VALUE", nullable = false)
    private BigDecimal premiumValue;

    @Column(name = "COVERAGE_VALUE", nullable = false)
    private BigDecimal coverageValue;

    @Column(name = "UPDATED_DATE", nullable = true)
    private LocalDateTime updatedAt;

    @Column(name = "CREATED_DATE", nullable = false)
    private LocalDateTime createdAt;

    @Version
    private Integer version;

    public Apolicy() {
        this.createdAt = LocalDateTime.now();
    }

    public Apolicy(
            final String document,
            final PolicyType policyType,
            final BigDecimal premiumValue,
            final BigDecimal coverageValue) {
        setDocument(document);
        setPolicyType(policyType);
        setPremiumValue(premiumValue);
        setCoverageValue(coverageValue);
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void setDocument(final String document) {
        if (ObjectUtils.isEmpty(document)) {
            throw new ApolicyCreationException("Document cannot be empty");
        }
        this.document = document;
    }

    public void setPolicyType(final PolicyType policyType) {
        if (Objects.isNull(policyType)) {
            throw new ApolicyCreationException("Policy type cannot be null");
        }
        this.policyType = policyType;
    }

    public void setPremiumValue(final BigDecimal premiumValue) {
        if (Objects.isNull(premiumValue)) {
            throw new ApolicyCreationException("Premium value cannot be null");
        }

        if (ObjectUtils.compare(premiumValue, BigDecimal.ZERO) <= 0) {
            throw new ApolicyCreationException("Premium value cannot be less than or equal to zero");
        }

        this.premiumValue = premiumValue;
    }

    public void setCoverageValue(final BigDecimal coverageValue) {
        if (Objects.isNull(coverageValue)) {
            throw new IllegalArgumentException("Coverage value cannot be null");
        }

        if (ObjectUtils.compare(coverageValue, premiumValue) <= 0) {
            throw new IllegalArgumentException("Coverage value cannot be equal or less than premium value");
        }

        this.coverageValue = coverageValue;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (this == obj) {
            return true;
        } else if (obj instanceof Apolicy other) {
            return Objects.equals(id, other.id);
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        final var sbToString = new StringBuilder(76);
        sbToString.append("Apolicy [id=").append(id)
                .append(", document=").append(document)
                .append(", policyType=").append(policyType)
                .append(", premiumValue=").append(premiumValue)
                .append(", coverageValue=").append(coverageValue)
                .append(", updateDate=").append(updatedAt)
                .append(", createDate=").append(createdAt)
                .append(']');

        return sbToString.toString();
    }
}
