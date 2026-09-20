package foodflow.domain.ports.in.Week;

import foodflow.domain.DTOs.WeekDTOs.CreateWeekRequestDTO;

public interface CreateWeekUseCase {
void createWeek(CreateWeekRequestDTO requestDto);
}
