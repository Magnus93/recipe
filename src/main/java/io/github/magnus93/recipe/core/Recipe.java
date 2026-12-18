package io.github.magnus93.recipe.core;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Recipe implements Identifiable {
        private String id;
        private String name;
        private Integer portions;
        private List<String> steps;
        private List<Ingredient> ingredients;
}
