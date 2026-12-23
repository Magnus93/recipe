package io.github.magnus93.recipe.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.github.magnus93.recipe.core.CursorPage;
import io.github.magnus93.recipe.core.InvalidContinuationException;
import io.github.magnus93.recipe.core.Pagination;
import io.github.magnus93.recipe.core.Recipe;
import io.github.magnus93.recipe.core.RecipeSearchCriteria;
import io.github.magnus93.recipe.core.RecipeService;

@RestController
@RequestMapping("/recipes")
public class RecipeRestController {

	private final RecipeService recipeService;

	public RecipeRestController(RecipeService recipeService) {
		this.recipeService = recipeService;
	}

	@GetMapping("/health")
	public ResponseEntity<Void> health() {
		return ResponseEntity.ok().build();
	}

	@GetMapping
	public PageResponse<RecipeResponse> getRecipes(
			@RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
			@RequestParam(required = false) String continuation,
			@RequestParam(required = false) String name) {
		CursorPage<Recipe> page = recipeService.search(
				new RecipeSearchCriteria(name),
				new Pagination(continuation, size));
		return new PageResponse<>(
				page.continuation(),
				page.items().stream().map(RecipeApiMapper::toResponse).toList());
	}

	@ExceptionHandler(InvalidContinuationException.class)
	public ResponseEntity<Void> invalidContinuation() {
		return ResponseEntity.badRequest().build();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public RecipeResponse createRecipe(@Valid @RequestBody RecipeCreateRequest request) {
		return RecipeApiMapper.toResponse(recipeService.create(RecipeApiMapper.map(request)));
	}

}
