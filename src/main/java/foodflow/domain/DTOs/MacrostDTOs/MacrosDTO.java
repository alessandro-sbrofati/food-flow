package foodflow.domain.DTOs.MacrostDTOs;

import jakarta.validation.constraints.PositiveOrZero;

public record MacrosDTO(
    
    @PositiveOrZero(message = "La proteína no puede ser negativa")
    double protein,

    @PositiveOrZero(message = "Los carbohidratos no pueden ser negativos")
    double carbohydrates,

    @PositiveOrZero(message = "Las grasas no pueden ser negativas")
    double fats,

    @PositiveOrZero(message = "Las calorías no pueden ser negativas")
    int calories) {
    

}
