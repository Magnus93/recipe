package io.github.magnus93.recipe.api;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.github.magnus93.recipe.core.RecipeService;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

	private final RecipeService recipeService;

	public RecipeController(RecipeService recipeService) {
		this.recipeService = recipeService;
	}

	@GetMapping("/health")
	public ResponseEntity<Void> health() {
		return ResponseEntity.ok().build();
	}

	@GetMapping
	public List<RecipeResponse> getRecipes() {
		return recipeService.findAll().stream()
				.map(RecipeApiMapper::toResponse)
				.toList();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public RecipeResponse createRecipe(@Valid @RequestBody RecipeCreateRequest request) {
		return RecipeApiMapper.toResponse(recipeService.create(RecipeApiMapper.toDto(request)));
	}

}
