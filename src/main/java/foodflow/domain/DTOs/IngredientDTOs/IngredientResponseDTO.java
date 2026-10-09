package foodflow.domain.dtos.IngredientDTOs;

import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import foodflow.domain.enums.IngredientType;

public record IngredientResponseDto(
    String ingredientId,
    String ingredientName,
    double grams,
    IngredientType type,
    MacrosDTO macros
) {

}
