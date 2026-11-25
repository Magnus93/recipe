package io.github.magnus93.recipe.persistence;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "recipe_steps")
@Getter
public class RecipeStepEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "recipe_id")
    private RecipeEntity recipe;

    private int position;

    @Column(nullable = false, columnDefinition = "text")
    private String text;
}
