package foodflow.domain.ports.in.Week;

import java.util.List;

import foodflow.domain.dtos.week.WeekResponseDTO;

public interface ListWeekUseCase {
    List<WeekResponseDTO> listWeeks();

}
