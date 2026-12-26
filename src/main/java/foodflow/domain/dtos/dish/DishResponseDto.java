package foodflow.domain.dtos.dish;

import java.util.List;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.macros.MacrosDto;

public record DishResponseDto(
        String dishId,
    String dishName,
    List<IngredientResponseDto> ingredients,
    MacrosDto totalMacrosDish
) {

}
