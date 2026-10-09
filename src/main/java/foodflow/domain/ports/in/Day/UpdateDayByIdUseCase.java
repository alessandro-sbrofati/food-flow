package foodflow.domain.ports.in.Day;
import foodflow.domain.dtos.day.UpdateDayRequestDto;

public interface UpdateDayByIdUseCase {
    void updateDayById(String dayId, UpdateDayRequestDto requestDto);
}
