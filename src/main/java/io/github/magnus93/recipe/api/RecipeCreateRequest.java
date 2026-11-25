package io.github.magnus93.recipe.api;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record RecipeCreateRequest(
		@NotBlank String name,
		Integer portions,
		List<@NotBlank String> steps,
		List<@Valid IngredientRequest> ingredients
) {}
