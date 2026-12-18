package io.github.magnus93.recipe.api;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class IngredientRequest {
		@NotBlank
		String name;

		BigDecimal amount;

		String unit;

		String note;
}
