package io.github.magnus93.recipe.core;

/**
 * Keyset pagination request.
 *
 * @param continuation opaque token from the previous page, or null for the first page
 * @param size         max number of items to return
 */
public record Pagination(String continuation, int size) {
}
