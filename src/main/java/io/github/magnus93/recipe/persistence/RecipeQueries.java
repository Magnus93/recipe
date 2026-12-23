package io.github.magnus93.recipe.persistence;

import io.github.magnus93.recipe.core.CursorPage;
import io.github.magnus93.recipe.core.Pagination;
import io.github.magnus93.recipe.core.RecipeSearchCriteria;

/** Hand-written queries, mixed into {@link RecipeRepository}. */
public interface RecipeQueries {

	/** Keyset-paginated search, ordered by (name, id). */
	CursorPage<RecipeEntity> search(RecipeSearchCriteria criteria, Pagination pagination);

}
