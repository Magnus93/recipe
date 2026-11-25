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

import io.github.magnus93.recipe.core.RecipeService;
import io.github.magnus93.recipe.core.RecipeDto;

@WebMvcTest(RecipeController.class)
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
	void getRecipesReturnsAll() throws Exception {
		given(recipeService.findAll()).willReturn(List.of(
				new RecipeDto("8fK2xQ9mT4aZ", "Pancakes", 4, List.of(), List.of()),
				new RecipeDto("Zq7Lm3Pw0bN1", "Tomato Soup", 2, List.of(), List.of())));

		mockMvc.perform(get("/recipes"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].name").value("Pancakes"))
				.andExpect(jsonPath("$[0].id").value("rec_8fK2xQ9mT4aZ"))
				.andExpect(jsonPath("$[0].portions").value(4));
	}

	@Test
	void createRecipeReturnsCreated() throws Exception {
		given(recipeService.create(any(RecipeDto.class))).willAnswer(invocation -> invocation.getArgument(0));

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
