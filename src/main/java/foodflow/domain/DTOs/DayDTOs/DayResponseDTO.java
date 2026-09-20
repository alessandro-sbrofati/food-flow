package foodflow.domain.DTOs.DayDTOs;

import java.util.List;

import foodflow.domain.DTOs.DishDTOs.DishResponseDTO;
import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;

public record DayResponseDTO(
    String dayId,
    String name,
    List<DishResponseDTO> foods,
    MacrosDTO totalDailyMacros

) {

}
