package foodflow.domain.ports.in.Week;

import foodflow.domain.dtos.week.UpdateWeekRequestDTO;

public interface UpdateWeekUseCase {

    void UpdateWeek (String weekId , UpdateWeekRequestDTO updateRequestDTO); 

}
