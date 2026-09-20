package foodflow.domain.DTOs.DishDTOs;

import java.util.List;

import foodflow.domain.DTOs.IngredientDTOs.IngredientResponseDTO;
import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;

public record DishResponseDTO(
        String dishId,
    String dishName,
    List<IngredientResponseDTO> ingredients,
    MacrosDTO totalMacrosDish
) {

}
