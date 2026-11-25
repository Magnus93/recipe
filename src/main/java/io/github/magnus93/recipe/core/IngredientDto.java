package io.github.magnus93.recipe.core;

import java.math.BigDecimal;

public record IngredientDto(
        String name,
        BigDecimal amount,
        String unit,
        String note
) {}
