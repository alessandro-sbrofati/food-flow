package foodflow.domain.dtos.ingredient;


import foodflow.domain.dtos.macros.MacrosDTO;
import foodflow.domain.dtos.macros.MacrosDto;
import foodflow.domain.enums.IngredientType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateIngredientRequestDto(
    @Size(min = 2, max = 30, message = "Minimo 2 caracteres y Maximo 30")
    @NotBlank(message = "Coloca un nombre al ingrediente")
    String ingredientName,

    @Positive(message = "Los gramos deben ser mayores a 0")
    double grams,

    @NotNull(message = "Tipo no seleccionado")
    IngredientType type,

    @NotNull(message = "Los macros son obligatorios")
    MacrosDto macros
) {

}
