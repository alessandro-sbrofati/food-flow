package foodflow.domain.dtos.dish;

import java.util.List;

import foodflow.domain.dtos.ingredient.IngredientResponseDTO;
import foodflow.domain.dtos.macros.MacrosDTO;

public record DishResponseDto(
        String dishId,
    String dishName,
    List<IngredientResponseDTO> ingredients,
    MacrosDTO totalMacrosDish
) {

}
