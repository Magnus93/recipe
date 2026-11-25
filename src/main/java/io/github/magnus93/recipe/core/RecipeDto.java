package io.github.magnus93.recipe.core;

import java.util.List;

public record RecipeDto(
        String id,
        String name,
        Integer portions,
        List<String> steps,
        List<IngredientDto> ingredients
) {}
