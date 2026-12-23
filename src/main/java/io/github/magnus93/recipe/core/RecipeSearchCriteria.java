package io.github.magnus93.recipe.core;

/**
 * Filters for searching recipes. A null field means "don't filter on it".
 *
 * @param name case-insensitive substring of the recipe name
 */
public record RecipeSearchCriteria(String name) {
}
