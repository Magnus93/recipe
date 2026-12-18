package io.github.magnus93.recipe.api;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RecipeCreateRequest {
	@NotBlank
	private String name;

	private Integer portions;

	private List<@NotBlank String> steps;

	private List<@Valid IngredientRequest> ingredients;
}
