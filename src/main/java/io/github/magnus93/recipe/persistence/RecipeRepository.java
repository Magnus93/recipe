package io.github.magnus93.recipe.persistence;

import java.util.List;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RecipeRepository extends JpaRepository<RecipeEntity, String> {

	@Query("select r from RecipeEntity r order by r.name, r.id")
	List<RecipeEntity> findFirstPage(Limit limit);

	/** Keyset pagination: recipes that sort after (name, id). */
	@Query("""
			select r from RecipeEntity r
			where r.name > :name or (r.name = :name and r.id > :id)
			order by r.name, r.id""")
	List<RecipeEntity> findPageAfter(@Param("name") String name, @Param("id") String id, Limit limit);

}
