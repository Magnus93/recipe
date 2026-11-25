package io.github.magnus93.recipe.api;

import java.util.List;

import io.github.magnus93.recipe.core.RecipeDto;

final class RecipeApiMapper {

	static final String ID_PREFIX = "rec_";

	private RecipeApiMapper() {
	}

	static RecipeDto toDto(RecipeRequest request) {
		return new RecipeDto(null, request.name(), request.portions(), List.of(), List.of());
	}

	static RecipeResponse toResponse(RecipeDto recipe) {
		return new RecipeResponse(ID_PREFIX + recipe.id(),recipe.name(), recipe.portions());
	}

}
