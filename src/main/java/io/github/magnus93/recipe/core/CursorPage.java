package io.github.magnus93.recipe.core;

import java.util.List;

/** One page of results; {@code continuation} is null when there are no more pages. */
public record CursorPage<T>(List<T> items, String continuation) {
}
