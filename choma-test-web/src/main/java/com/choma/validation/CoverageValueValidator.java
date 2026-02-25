package com.choma.validation;

import java.math.BigDecimal;

import org.apache.commons.lang3.ObjectUtils;

import com.choma.dto.ApolicyPostRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CoverageValueValidator implements ConstraintValidator<CoverageValueConstraint, ApolicyPostRequest> {

    @Override
    public boolean isValid(final ApolicyPostRequest value, final ConstraintValidatorContext context) {

        if (value != null && (value.coverageValue() == null
                || ObjectUtils.compare(value.coverageValue(), BigDecimal.ZERO) == 0)) {
            return true;
        }

        return value != null && ObjectUtils.compare(value.coverageValue(), value.premiumValue()) >= 0;
    }
}
