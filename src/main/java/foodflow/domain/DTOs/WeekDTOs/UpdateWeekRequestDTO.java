package foodflow.domain.DTOs.WeekDTOs;

import java.util.List;

import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import foodflow.domain.model.Day;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateWeekRequestDTO(
    @Size(min = 3, max = 20, message = "Minimo 3 caracteres y Maximo 20")
    @NotBlank(message = "Coloca un nombre a la semana")
    String weekname,

    @NotEmpty(message = "La semana necesita al menos un dia")
    List<Day> days,

    @Valid
    @NotNull(message = "Los macros son obligatorios")
    MacrosDTO totalWeeklyMacros
) {

}
