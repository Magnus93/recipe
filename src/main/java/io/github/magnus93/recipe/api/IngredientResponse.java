package io.github.magnus93.recipe.api;

import java.math.BigDecimal;

public record IngredientResponse(
		String name,
		BigDecimal amount,
		String unit,
		String note
) {}
