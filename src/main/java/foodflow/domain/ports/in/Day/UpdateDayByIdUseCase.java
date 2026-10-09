package foodflow.domain.ports.in.Day;
import foodflow.domain.dtos.DayDTOs.UpdateDayRequestDto;
import foodflow.domain.dtos.DayDTOs.UpdateDayRequestDto;

public interface UpdateDayByIdUseCase {
    void updateDayById(String dayId, UpdateDayRequestDto requestDto);
}
