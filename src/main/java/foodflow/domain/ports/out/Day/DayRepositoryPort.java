package foodflow.domain.ports.out.Day;

import java.util.List;
import java.util.Optional;
import foodflow.domain.model.Day;

public interface DayRepositoryPort {

    Day save(Day day);
    void deleteById(String dayId);
    List<Day> findAll();
    Optional<Day> findById(String dayId);

}