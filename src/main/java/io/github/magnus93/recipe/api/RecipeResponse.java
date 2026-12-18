package io.github.magnus93.recipe.api;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class RecipeResponse {
		String id;
		String name;
		Integer portions;
		List<String> steps;
		List<IngredientResponse> ingredients;
}
