package foodflow.domain.ports.in.Week;


import foodflow.domain.dtos.week.UpdateWeekRequestDto;

public interface UpdateWeekUseCase {

    void UpdateWeek (String weekId , UpdateWeekRequestDto updateRequestDTO);

}
