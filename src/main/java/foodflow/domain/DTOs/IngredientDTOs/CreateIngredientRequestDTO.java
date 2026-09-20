package foodflow.domain.DTOs.IngredientDTOs;

import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Macros;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateIngredientRequestDTO(

    @Size(min = 2, max = 30, message = "Minimo 2 caracteres y Maximo 30")
    @NotBlank(message = "Coloca un nombre al ingrediente")
    String ingredientName,

    @Positive(message = "Los gramos deben ser mayores a 0")
    double grams,

    @NotNull(message = "Selecciona un tipo de ingrediente")
    IngredientType type,

    @NotNull(message = "Los macros son obligatorios")
    MacrosDTO macros
) {

}
