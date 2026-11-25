package io.github.magnus93.recipe.core;

import java.util.List;

/** One page of results; {@code next} is null when there are no more pages. */
public record CursorPage<T>(List<T> items, RecipeCursor next) {
}
