package com.choma.dto;

import java.math.BigDecimal;

import com.choma.domain.PolicyType;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ApolicyGetByIdResponse", description = "Response structure to find Apolicy by Id")
public record ApolicyGetByIdResponse(

		@Schema(name = "id", description = "The apolicy identification", requiredMode = Schema.RequiredMode.REQUIRED, example = "3") //
		@JsonProperty(value = "id", required = true) //
		Long id,

		@Schema(name = "document", description = "The apolicy document", requiredMode = Schema.RequiredMode.REQUIRED, example = "12345678900") //
		@JsonProperty(value = "document", required = true) //
		String document,

		@Schema(name = "policyType", description = "The apolicy type", requiredMode = Schema.RequiredMode.REQUIRED, example = "AUTO") //
		@JsonProperty(value = "policyType", required = true) //
		PolicyType policyType,

		@Schema(name = "premiumValue", description = "The apolicy premium value", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000.00") //
		@JsonProperty(value = "premiumValue", required = true) //
		BigDecimal premiumValue,

		@Schema(name = "coverageValue", description = "The apolicy coverage value", requiredMode = Schema.RequiredMode.REQUIRED, example = "10000.00") //
		@JsonProperty(value = "coverageValue", required = true) //
		BigDecimal coverageValue) {
}
