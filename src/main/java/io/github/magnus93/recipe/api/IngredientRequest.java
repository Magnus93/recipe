package io.github.magnus93.recipe.api;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;

public record IngredientRequest(
		@NotBlank String name,
		BigDecimal amount,
		String unit,
		String note
) {}
