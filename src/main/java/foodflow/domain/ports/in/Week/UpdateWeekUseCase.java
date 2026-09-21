package foodflow.domain.ports.in.Week;

import foodflow.domain.DTOs.WeekDTOs.UpdateWeekRequestDTO;

public interface UpdateWeekUseCase {

    void UpdateWeek (String weekId , UpdateWeekRequestDTO updateRequestDTO); 

}
