package foodflow.domain.dtos.WeekDTOs;

import java.util.List;

import foodflow.domain.dtos.MacrostDTOs.MacrosDto;
import foodflow.domain.dtos.MacrostDTOs.MacrosDto;

public record WeekResponseDto(
    String weekId,
    String weekname,
    List<foodflow.domain.dtos.DayDTOs.DayResponseDto> days,
    MacrosDto totalWeeklyMacros
) {

}
