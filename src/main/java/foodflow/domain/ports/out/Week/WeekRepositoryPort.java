package foodflow.domain.ports.out.Week;

import java.util.List;
import java.util.Optional;
import foodflow.domain.model.Week;

public interface WeekRepositoryPort {

    Week save(Week week);
    void deleteById(String weekId);
    List<Week> findAll();
    Optional<Week> findById(String weekId);

}