package io.github.magnus93.recipe.api;

import java.util.List;

import io.github.magnus93.recipe.core.IngredientDto;
import io.github.magnus93.recipe.core.RecipeDto;

final class RecipeApiMapper {

	static final String ID_PREFIX = "rec_";

	private RecipeApiMapper() {
	}

	static RecipeDto toDto(RecipeCreateRequest request) {
		return new RecipeDto(
				null,
				request.name(),
				request.portions(),
				request.steps() == null ? List.of() : request.steps(),
				request.ingredients() == null ? List.of()
						: request.ingredients().stream().map(RecipeApiMapper::toDto).toList());
	}

	static IngredientDto toDto(IngredientRequest request) {
		return new IngredientDto(request.name(), request.amount(), request.unit(), request.note());
	}

	static RecipeResponse toResponse(RecipeDto recipe) {
		return new RecipeResponse(
				ID_PREFIX + recipe.id(),
				recipe.name(),
				recipe.portions(),
				recipe.steps(),
				recipe.ingredients().stream().map(RecipeApiMapper::toResponse).toList());
	}

	static IngredientResponse toResponse(IngredientDto ingredient) {
		return new IngredientResponse(ingredient.name(), ingredient.amount(), ingredient.unit(), ingredient.note());
	}

}
