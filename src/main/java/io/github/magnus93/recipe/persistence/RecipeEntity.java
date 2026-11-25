package io.github.magnus93.recipe.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "recipes")
@Getter
@Setter
public class RecipeEntity {

	@Id
	@Column(length = RandomId.LENGTH)
	private String id;

	@NotBlank
	private String name;

	private Integer portions;

	@OneToMany(mappedBy = "recipe")
	@OrderBy("position")
	private List<RecipeStepEntity> steps = new ArrayList<>();

	@OneToMany(mappedBy = "recipe")
	@OrderBy("position")
	private List<RecipeIngredientEntity> ingredients = new ArrayList<>();

	protected RecipeEntity() {
		// required by JPA
	}

	public RecipeEntity(String name, Integer portions) {
		this.name = name;
		this.portions = portions;
	}

	@PrePersist
	void assignId() {
		if (id == null) {
			id = RandomId.generate();
		}
	}
}
