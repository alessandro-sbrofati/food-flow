package foodflow.domain.DTOs.IngredientDTOs;

import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import foodflow.domain.enums.IngredientType;

public record IngredientResponseDTO(
    String ingredientId,
    String ingredientName,
    double grams,
    IngredientType type,
    MacrosDTO macros
) {

}
