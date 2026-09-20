package foodflow.domain.DTOs.WeekDTOs;

import java.util.List;

import foodflow.domain.DTOs.DayDTOs.DayResponseDTO;
import foodflow.domain.DTOs.MacrostDTOs.MacrosDTO;

public record WeekResponseDTO(
    String weekId,
    String weekname,
    List<DayResponseDTO> days,
    MacrosDTO totalWeeklyMacros
) {

}
