package foodflow.domain.ports.in.Week;

import java.util.List;

import foodflow.domain.DTOs.WeekDTOs.WeekResponseDTO;

public interface ListWeekUseCase {
    List<WeekResponseDTO> listWeeks();

}
