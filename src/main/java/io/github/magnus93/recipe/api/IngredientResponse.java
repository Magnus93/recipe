package io.github.magnus93.recipe.api;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class IngredientResponse {
		String name;
		BigDecimal amount;
		String unit;
		String note;
}
