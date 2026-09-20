package foodflow.domain.ports.in.Day;
import foodflow.domain.DTOs.CreateDayRequestDTO;


public interface CreateDayUseCase {
    public void createDay ( CreateDayRequestDTO requestDto);

}
