package foodflow.domain.DTOs.DayDTOs;

import java.util.List;

import foodflow.domain.DTOs.DishDTOs.DishResponseDTO;
import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDayRequestDTO(
    @Size (min = 3, max = 20 , message= "Minimo 3 caracteres y Maximo 20")
    @NotBlank (message = "Coloca un nombre al dia")
    String dayName,
    
    List<DishResponseDTO> foods,

    MacrosDTO totalDailyMacros

) {}
