package foodflow.domain.dtos.week;

import java.util.List;

import foodflow.domain.dtos.macros.MacrosDto;

public record WeekResponseDto(
    String weekId,
    String weekname,
    List<foodflow.domain.dtos.day.DayResponseDto> days,
    MacrosDto totalWeeklyMacros
) {

}
