package foodflow.domain.dtos.DayDTOs;

import java.util.List;

import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import foodflow.domain.model.Dish;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;


public record UpdateDayRequestDto(
    @Size(min = 3, max = 20, message = "Minimo 3 caracteres y Maximo 20")
    @NotBlank(message = "Coloca un nombre al dia")
    String dayName,

    List<Dish> foods,

    @Valid
    @NotNull(message = "Los macros son obligatorios")
    MacrosDTO totalDailyMacros
) {

}
