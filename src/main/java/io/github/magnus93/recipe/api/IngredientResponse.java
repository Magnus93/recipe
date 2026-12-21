package io.github.magnus93.recipe.api;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class IngredientResponse {
	@NotBlank
	String name;
	BigDecimal amount;
	String unit;
	String note;
}
