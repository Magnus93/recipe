package io.github.magnus93.recipe.persistence;

import org.springframework.stereotype.Component;

import io.github.magnus93.recipe.core.Recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Component
public class RecipeDbMapper {

	private final IngredientDbMapper ingredientMapper;

	public RecipeDbMapper(IngredientDbMapper ingredientMapper) {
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

	public RecipeEntity toEntity(Recipe recipe) {
		return RecipeEntity.builder()
				.name(recipe.getName())
				.portions(recipe.getPortions())
				.steps(recipe.getSteps().stream()
						.map(text -> RecipeStepEntity.builder().text(text).build())
						.collect(Collectors.toCollection(ArrayList::new)))
				.ingredients(recipe.getIngredients().stream()
						.map(ingredientMapper::toEntity)
						.collect(Collectors.toCollection(ArrayList::new)))
				.build();
	}

}
