package io.github.magnus93.recipe.persistence;

import org.springframework.stereotype.Component;

import io.github.magnus93.recipe.core.Ingredient;

@Component
public class IngredientEntityMapper {

	public Ingredient map(RecipeIngredientEntity entity) {
		return Ingredient.builder()
				.name(entity.getName())
				.amount(entity.getAmount())
				.unit(entity.getUnit())
				.note(entity.getNote())
				.build();
	}

}
