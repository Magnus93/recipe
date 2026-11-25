package io.github.magnus93.recipe.api;

import jakarta.validation.constraints.NotBlank;

public record RecipeRequest(@NotBlank String name, Integer portions) {
}
