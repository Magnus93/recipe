package io.github.magnus93.recipe.api;

import io.github.magnus93.recipe.core.Ingredient;
import io.github.magnus93.recipe.core.Recipe;

final class RecipeApiMapper {

	static final String ID_PREFIX = "rec_";

	private RecipeApiMapper() {
	}

	static Recipe map(RecipeCreateRequest request) {
		return Recipe.builder()
				.name(request.getName())
				.portions(request.getPortions())
				.steps(request.getSteps())
				.ingredients(request.getIngredients().stream().map(RecipeApiMapper::map).toList())
				.build();
	}

	static Ingredient map(IngredientRequest request) {
		return Ingredient.builder()
				.name(request.getName())
				.amount(request.getAmount())
				.unit(request.getUnit())
				.note(request.getNote())
				.build();
	}

	static RecipeResponse toResponse(Recipe recipe) {
		return RecipeResponse.builder()
				.id(ID_PREFIX + recipe.getId())
				.name(recipe.getName())
				.portions(recipe.getPortions())
				.steps(recipe.getSteps())
				.ingredients(recipe.getIngredients().stream().map(RecipeApiMapper::toResponse).toList())
				.build();
	}

	static IngredientResponse toResponse(Ingredient ingredient) {
		return IngredientResponse.builder()
				.name(ingredient.getName())
				.amount(ingredient.getAmount())
				.unit(ingredient.getUnit())
				.note(ingredient.getNote())
				.build();
	}

}
