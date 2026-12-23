package io.github.magnus93.recipe.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<RecipeEntity, String>, RecipeQueries {

}
