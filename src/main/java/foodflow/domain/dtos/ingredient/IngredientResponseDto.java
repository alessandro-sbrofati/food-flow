package foodflow.domain.dtos.ingredient;

import foodflow.domain.dtos.macros.MacrosDto;
import foodflow.domain.enums.IngredientType;

public record IngredientResponseDto(
    String ingredientId,
    String ingredientName,
    double calories,
    double grams,
    IngredientType type,
    MacrosDto macros
) {

}
