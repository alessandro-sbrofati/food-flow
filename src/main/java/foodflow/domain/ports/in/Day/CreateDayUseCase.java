package foodflow.domain.ports.in.Day;
import foodflow.domain.dtos.day.CreateDayRequestDto;


public interface CreateDayUseCase {
    public void createDay ( CreateDayRequestDto requestDto);

}
