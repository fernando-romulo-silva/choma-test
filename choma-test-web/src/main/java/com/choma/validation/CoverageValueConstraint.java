package com.choma.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CoverageValueValidator.class)
public @interface CoverageValueConstraint {
    String message() default "Coverage value cannot be equal or less than premium value";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
