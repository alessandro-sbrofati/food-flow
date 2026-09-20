package foodflow.domain.ports.in.Day;
import foodflow.domain.DTOs.DayDTOs.UpdateDayRequestDTO;

public interface UpdateDayByIdUseCase {
    void updateDayById(String dayId, UpdateDayRequestDTO requestDto);
}
