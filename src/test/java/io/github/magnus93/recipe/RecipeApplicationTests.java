package io.github.magnus93.recipe;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class RecipeApplicationTests {

	@Test
	void contextLoads() {
	}

}
