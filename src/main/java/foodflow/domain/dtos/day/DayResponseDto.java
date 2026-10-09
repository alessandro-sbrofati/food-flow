package foodflow.domain.dtos.day;

import java.util.List;

import foodflow.domain.dtos.dish.DishResponseDTO;
import foodflow.domain.dtos.macros.MacrosDTO;

public record DayResponseDto(
    String dayId,
    String name,
    List<DishResponseDTO> foods,
    MacrosDTO totalDailyMacros

) {

}
