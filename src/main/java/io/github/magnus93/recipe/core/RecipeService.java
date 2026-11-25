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

	public RecipeService(RecipeRepository recipeRepository) {
		this.recipeRepository = recipeRepository;
	}

	/**
	 * @param after  where the previous page ended, or null for the first page
	 * @param size   max number of recipes to return
	 */
	@Transactional(readOnly = true)
	public CursorPage<RecipeDto> findPage(RecipeCursor after, int size) {
		// Fetch one extra row to find out if there is a next page.
		Limit limit = Limit.of(size + 1);
		List<RecipeEntity> rows = after == null
				? recipeRepository.findFirstPage(limit)
				: recipeRepository.findPageAfter(after.name(), after.id(), limit);

		boolean hasMore = rows.size() > size;
		List<RecipeDto> items = rows.stream().limit(size).map(RecipeEntityMapper::toDto).toList();

		RecipeCursor next = null;
		if (hasMore) {
			RecipeDto last = items.getLast();
			next = new RecipeCursor(last.name(), last.id());
		}
		return new CursorPage<>(items, next);
	}

	public RecipeDto create(RecipeDto recipe) {
		return RecipeEntityMapper.toDto(recipeRepository.save(RecipeEntityMapper.toEntity(recipe)));
	}

}
