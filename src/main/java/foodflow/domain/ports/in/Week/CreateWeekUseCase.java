package foodflow.domain.ports.in.Week;

import foodflow.domain.dtos.week.CreateWeekRequestDto;

public interface CreateWeekUseCase {
void createWeek(CreateWeekRequestDto requestDto);
}
