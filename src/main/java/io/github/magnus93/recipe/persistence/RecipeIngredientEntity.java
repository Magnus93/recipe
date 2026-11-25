package io.github.magnus93.recipe.persistence;

import jakarta.persistence.*;

import java.math.BigDecimal;

import lombok.Getter;

@Entity
@Table(name = "recipe_ingredients")
@Getter
public class RecipeIngredientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "recipe_id")
    private RecipeEntity recipe;

    private int position;

    @Column(nullable = false)
    private String name;

    private BigDecimal amount;   // null = "to taste"
    private String unit;         // null = no unit, e.g. "2 eggs"
    private String note;
}
