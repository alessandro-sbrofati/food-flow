package foodflow.domain.dtos.ingredient;

import foodflow.domain.dtos.macros.MacrosDTO;
import foodflow.domain.enums.IngredientType;

public record IngredientResponseDto(
    String ingredientId,
    String ingredientName,
    double grams,
    IngredientType type,
    MacrosDTO macros
) {

}
