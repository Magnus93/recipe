package io.github.magnus93.recipe.api;

import java.util.List;

public record RecipeResponse(
		String id,
		String name,
		Integer portions,
		List<String> steps,
		List<IngredientResponse> ingredients
) {}
