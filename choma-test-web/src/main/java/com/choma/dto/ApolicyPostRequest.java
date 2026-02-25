package com.choma.dto;

import java.math.BigDecimal;

import com.choma.validation.CoverageValueConstraint;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@CoverageValueConstraint
@Schema(name = "ApolicyPostRequest", description = "Request structure to create an Apolicy")
public record ApolicyPostRequest(
		@Schema(name = "document", description = "The apolicy document", requiredMode = Schema.RequiredMode.REQUIRED, example = "26956516") //
		@NotBlank(message = "The 'document' cannot be blank") //
		String document,

		@Schema(name = "policyType", description = "The apolicy policy type", requiredMode = Schema.RequiredMode.REQUIRED, example = "AUTO") //
		@NotBlank(message = "The 'policyType' cannot be blank") //
		String policyType,

		@Schema(name = "premiumValue", description = "The apolicy premium value", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000.00") //
		@Min(value = 1, message = "The 'premiumValue' must be greater than zero") //
		@NotNull(message = "The 'premiumValue' cannot be null") //
		BigDecimal premiumValue,

		@Schema(name = "coverageValue", description = "The apolicy coverage value", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000.00") //
		@NotNull(message = "The 'coverageValue' cannot be null") //
		@Min(value = 1, message = "The 'coverageValue' must be greater than zero") //
		BigDecimal coverageValue) {
}
