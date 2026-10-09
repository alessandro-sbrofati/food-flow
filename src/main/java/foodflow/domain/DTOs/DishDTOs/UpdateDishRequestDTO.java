package foodflow.domain.dtos.DishDTOs;

import java.util.List;

import foodflow.domain.DTOs.IngredientDTOs.IngredientResponseDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record UpdateDishRequestDto(
    @Size(min = 3, max = 30, message = "Minimo 3 caracteres y Maximo 30")
    @NotBlank(message = "Coloca un nombre al plato")
    String dishName,

    @NotEmpty(message = "El plato necesita al menos un ingrediente")
    List<IngredientResponseDTO> ingredientsList
) {

}
