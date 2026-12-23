package foodflow.domain.ports.out.Dish;

import java.util.List;
import java.util.Optional;
import foodflow.domain.model.Dish;

public interface DishRepositoryOutPort {

    Dish save(Dish dish);
    void deleteById(String dishId);
    List<Dish> findAll();
    Optional<Dish> findById(String dishId);
    Optional<Dish> findByName (String dishName);
}