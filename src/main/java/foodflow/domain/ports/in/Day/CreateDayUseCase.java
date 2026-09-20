package foodflow.domain.ports.in.Day;
import foodflow.domain.DTOs.DayDTOs.CreateDayRequestDTO;


public interface CreateDayUseCase {
    public void createDay ( CreateDayRequestDTO requestDto);

}
