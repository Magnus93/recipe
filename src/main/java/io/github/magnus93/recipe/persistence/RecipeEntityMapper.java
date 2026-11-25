package io.github.magnus93.recipe.persistence;

import io.github.magnus93.recipe.core.IngredientDto;
import io.github.magnus93.recipe.core.RecipeDto;

public final class RecipeEntityMapper {

	private RecipeEntityMapper() {
	}

	public static RecipeDto toDto(RecipeEntity entity) {
		return new RecipeDto(
				entity.getId(),
				entity.getName(),
				entity.getPortions(),
				entity.getSteps().stream().map(RecipeStepEntity::getText).toList(),
				entity.getIngredients().stream().map(RecipeEntityMapper::toDto).toList());
	}

	public static IngredientDto toDto(RecipeIngredientEntity entity) {
		return new IngredientDto(entity.getName(), entity.getAmount(), entity.getUnit(), entity.getNote());
	}

	// TODO: steps and ingredients are not mapped yet
	public static RecipeEntity toEntity(RecipeDto dto) {
		return new RecipeEntity(dto.name(), dto.portions());
	}

}
