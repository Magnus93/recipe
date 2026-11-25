package io.github.magnus93.recipe.api;

import java.util.List;

/** {@code continuation} is null on the last page. */
public record PageResponse<T>(
		String continuation,
		List<T> items
) {}
