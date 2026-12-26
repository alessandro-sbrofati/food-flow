package foodflow.domain.dtos.day;

import java.util.List;

import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.dtos.macros.MacrosDto;

public record DayResponseDto(
    String dayId,
    String name,
    List<DishResponseDto> foods,
    MacrosDto totalDailyMacros

) {

}
