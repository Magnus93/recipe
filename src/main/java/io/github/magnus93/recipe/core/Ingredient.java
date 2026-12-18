package io.github.magnus93.recipe.core;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class Ingredient {
    String name;
    BigDecimal amount;
    String unit;
    String note;
}
