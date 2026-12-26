package foodflow.domain.ports.in.Week;

import java.util.List;

import foodflow.domain.dtos.week.WeekResponseDto;

public interface ListWeekUseCase {
    List<WeekResponseDto> listWeeks();

}
