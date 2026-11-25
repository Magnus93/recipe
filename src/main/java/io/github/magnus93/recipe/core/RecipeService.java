package io.github.magnus93.recipe.core;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.github.magnus93.recipe.persistence.RecipeEntityMapper;
import io.github.magnus93.recipe.persistence.RecipeRepository;

@Service
@Transactional
public class RecipeService {

	private final RecipeRepository recipeRepository;

	public RecipeService(RecipeRepository recipeRepository) {
		this.recipeRepository = recipeRepository;
	}

	@Transactional(readOnly = true)
	public List<RecipeDto> findAll() {
		return recipeRepository.findAll().stream()
				.map(RecipeEntityMapper::toDto)
				.toList();
	}

	public RecipeDto create(RecipeDto recipe) {
		return RecipeEntityMapper.toDto(recipeRepository.save(RecipeEntityMapper.toEntity(recipe)));
	}

}
