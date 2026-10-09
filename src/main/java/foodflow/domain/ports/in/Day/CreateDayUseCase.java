package foodflow.domain.ports.in.Day;
import foodflow.domain.dtos.day.CreateDayRequestDTO;


public interface CreateDayUseCase {
    public void createDay ( CreateDayRequestDTO requestDto);

}
