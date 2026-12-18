package io.github.magnus93.recipe.core;

import java.util.List;

import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.github.magnus93.recipe.persistence.RecipeEntity;
import io.github.magnus93.recipe.persistence.RecipeEntityMapper;
import io.github.magnus93.recipe.persistence.RecipeRepository;

@Service
@Transactional
public class RecipeService {

	private final RecipeRepository recipeRepository;
	private final RecipeEntityMapper recipeMapper;

	public RecipeService(RecipeRepository recipeRepository, RecipeEntityMapper recipeMapper) {
		this.recipeRepository = recipeRepository;
		this.recipeMapper = recipeMapper;
	}

	/**
	 * @param after  where the previous page ended, or null for the first page
	 * @param size   max number of recipes to return
	 */
	@Transactional(readOnly = true)
	public CursorPage<Recipe> findPage(RecipeCursor after, int size) {
		// Fetch one extra row to find out if there is a next page.
		Limit limit = Limit.of(size + 1);
		List<RecipeEntity> rows = after == null
				? recipeRepository.findFirstPage(limit)
				: recipeRepository.findPageAfter(after.name(), after.id(), limit);

		boolean hasMore = rows.size() > size;
		List<Recipe> items = rows.stream().limit(size).map(recipeMapper::map).toList();

		RecipeCursor next = null;
		if (hasMore) {
			Recipe last = items.getLast();
			next = new RecipeCursor(last.getName(), last.getId());
		}
		return new CursorPage<>(items, next);
	}

	public Recipe create(Recipe recipe) {
		return recipeMapper.map(recipeRepository.save(recipeMapper.toEntity(recipe)));
	}

}
