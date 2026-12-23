package io.github.magnus93.recipe.core;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.github.magnus93.recipe.persistence.RecipeEntity;
import io.github.magnus93.recipe.persistence.RecipeDbMapper;
import io.github.magnus93.recipe.persistence.RecipeRepository;
import io.github.magnus93.recipe.persistence.RecipeSearchRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class RecipeService {

	private final RecipeRepository recipeRepository;
	private final RecipeSearchRepository recipeSearchRepository;
	private final RecipeDbMapper recipeMapper;

	@Transactional(readOnly = true)
	public CursorPage<Recipe> search(RecipeSearchCriteria criteria, Pagination pagination) {
		CursorPage<RecipeEntity> page = recipeSearchRepository.search(criteria, pagination);
		return new CursorPage<>(
				page.items().stream().map(recipeMapper::map).toList(),
				page.continuation());
	}

	public Recipe create(Recipe recipe) {
		return recipeMapper.map(recipeRepository.save(recipeMapper.toEntity(recipe)));
	}

}
