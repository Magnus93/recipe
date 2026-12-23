package io.github.magnus93.recipe.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import io.github.magnus93.recipe.core.CursorPage;
import io.github.magnus93.recipe.core.InvalidContinuationException;
import io.github.magnus93.recipe.core.Pagination;
import io.github.magnus93.recipe.core.RecipeSearchCriteria;
import io.github.magnus93.recipe.core.RecipeService;
import io.github.magnus93.recipe.core.Recipe;

@WebMvcTest(RecipeRestController.class)
class RecipeControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private RecipeService recipeService;

	@Test
	void healthReturnsOk() throws Exception {
		mockMvc.perform(get("/recipes/health"))
				.andExpect(status().isOk());
	}

	@Test
	void getRecipesReturnsPageWithNextToken() throws Exception {
		given(recipeService.search(new RecipeSearchCriteria(null), new Pagination(null, 2))).willReturn(new CursorPage<>(
				List.of(
						Recipe.builder()
								.id("8fK2xQ9mT4aZ")
								.name("Pancakes")
								.portions(4)
								.steps(List.of())
								.ingredients(List.of())
								.build(),
						Recipe.builder()
								.id("Zq7Lm3Pw0bN1")
								.name("Tomato Soup")
								.portions(2)
								.steps(List.of())
								.ingredients(List.of())
								.build()),
				"next-token"));

		mockMvc.perform(get("/recipes").param("size", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items.length()").value(2))
				.andExpect(jsonPath("$.items[0].name").value("Pancakes"))
				.andExpect(jsonPath("$.items[0].id").value("rec_8fK2xQ9mT4aZ"))
				.andExpect(jsonPath("$.items[0].portions").value(4))
				.andExpect(jsonPath("$.continuation").value("next-token"));
	}

	@Test
	void getRecipesPassesTokenAndFilterToService() throws Exception {
		given(recipeService.search(new RecipeSearchCriteria("soup"), new Pagination("some-token", 20)))
				.willReturn(new CursorPage<>(List.of(), null));

		mockMvc.perform(get("/recipes").param("continuation", "some-token").param("name", "soup"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items.length()").value(0))
				.andExpect(jsonPath("$.continuation").doesNotExist());
	}

	@Test
	void getRecipesWithInvalidTokenIsRejected() throws Exception {
		given(recipeService.search(any(), any())).willThrow(new InvalidContinuationException("bad"));

		mockMvc.perform(get("/recipes").param("continuation", "bad"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void getRecipesWithTooLargePageSizeIsRejected() throws Exception {
		mockMvc.perform(get("/recipes").param("size", "101"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void createRecipeReturnsCreated() throws Exception {
		given(recipeService.create(any(Recipe.class))).willAnswer(invocation -> invocation.getArgument(0));

		mockMvc.perform(post("/recipes")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name": "Pancakes", "portions": 4}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Pancakes"));
	}

	@Test
	void createRecipeWithBlankNameIsRejected() throws Exception {
		mockMvc.perform(post("/recipes")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name": ""}
								"""))
				.andExpect(status().isBadRequest());
	}

}
