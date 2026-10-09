package foodflow.domain.dtos.day;

import java.util.List;

import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.dtos.macros.MacrosDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDayRequestDto(
    @Size (min = 3, max = 20 , message= "Minimo 3 caracteres y Maximo 20")
    @NotBlank (message = "Coloca un nombre al dia")
    String dayName,
    List<DishResponseDto> foods,

    MacrosDto totalDailyMacros

) {}
