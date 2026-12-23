package io.github.magnus93.recipe.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ListIndexBase;

@Entity
@Table(name = "recipes", indexes = @Index(name = "idx_recipes_name_id", columnList = "name, id")) // for keyset pagination
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED) // required by JPA
@AllArgsConstructor(access = AccessLevel.PRIVATE) // required by @Builder
@Getter
@Setter
public class RecipeEntity {

	@Id
	@Column(length = RandomId.LENGTH)
	private String id;

	@NotBlank
	private String name;

	private Integer portions;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id", nullable = false)
	@OrderColumn(name = "position")
	@ListIndexBase(1)
	@Builder.Default
	private List<RecipeStepEntity> steps = new ArrayList<>();

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id", nullable = false)
	@OrderColumn(name = "position")
	@ListIndexBase(1)
	@Builder.Default
	private List<RecipeIngredientEntity> ingredients = new ArrayList<>();

	@PrePersist
	void assignId() {
		if (id == null) {
			id = RandomId.generate();
		}
	}
}
