package foodflow.domain.dtos.WeekDTOs;

import java.util.List;

import foodflow.domain.dtos.MacrostDTOs.MacrosDto;
import foodflow.domain.dtos.MacrostDTOs.MacrosDto;
import foodflow.domain.model.Day;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateWeekRequestDto(
    @Size(min = 3, max = 20, message = "Minimo 3 caracteres y Maximo 20")
    @NotBlank(message = "Coloca un nombre a la semana")
    String weekname,

    
    List<Day> days,

    @Valid
    @NotNull(message = "Los macros son obligatorios")
    MacrosDto totalWeeklyMacros
) {

    

}
