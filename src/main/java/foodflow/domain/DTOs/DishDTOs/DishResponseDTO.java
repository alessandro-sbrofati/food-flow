package foodflow.domain.dtos.DishDTOs;

import java.util.List;

import foodflow.domain.DTOs.IngredientDTOs.IngredientResponseDTO;
import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;

public record DishResponseDto(
        String dishId,
    String dishName,
    List<IngredientResponseDTO> ingredients,
    MacrosDTO totalMacrosDish
) {

}
