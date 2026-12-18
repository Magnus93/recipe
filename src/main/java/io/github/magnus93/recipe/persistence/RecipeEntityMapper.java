package io.github.magnus93.recipe.persistence;

import org.springframework.stereotype.Component;

import io.github.magnus93.recipe.core.Recipe;

@Component
public class RecipeEntityMapper {

	private final IngredientEntityMapper ingredientMapper;

	public RecipeEntityMapper(IngredientEntityMapper ingredientMapper) {
		this.ingredientMapper = ingredientMapper;
	}

	public Recipe map(RecipeEntity entity) {
		return Recipe.builder()
				.id(entity.getId())
				.name(entity.getName())
				.portions(entity.getPortions())
				.steps(entity.getSteps().stream().map(RecipeStepEntity::getText).toList())
				.ingredients(entity.getIngredients().stream().map(ingredientMapper::map).toList())
				.build();
	}

	// TODO: steps and ingredients are not mapped yet
	public RecipeEntity toEntity(Recipe recipe) {
		return new RecipeEntity(recipe.getName(), recipe.getPortions());
	}

}
