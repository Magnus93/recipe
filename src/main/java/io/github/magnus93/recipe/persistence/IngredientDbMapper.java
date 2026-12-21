package io.github.magnus93.recipe.persistence;

import org.springframework.stereotype.Component;

import io.github.magnus93.recipe.core.Ingredient;

@Component
public class IngredientDbMapper {

	public Ingredient map(RecipeIngredientEntity entity) {
		return Ingredient.builder()
				.name(entity.getName())
				.amount(entity.getAmount())
				.unit(entity.getUnit())
				.note(entity.getNote())
				.build();
	}

	public RecipeIngredientEntity toEntity(Ingredient ingredient) {
		return RecipeIngredientEntity.builder()
				.name(ingredient.getName())
				.amount(ingredient.getAmount())
				.unit(ingredient.getUnit())
				.note(ingredient.getNote())
				.build();
	}

}
