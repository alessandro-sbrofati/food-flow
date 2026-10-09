package foodflow.domain.ports.in.Week;

import foodflow.domain.dtos.week.CreateWeekRequestDTO;

public interface CreateWeekUseCase {
void createWeek(CreateWeekRequestDTO requestDto);
}
