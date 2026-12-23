package foodflow.domain.ports.in.Dish;

import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.model.Dish;

import java.util.List;

public interface ListDishUseCase {

    public List<DishResponseDto> listAllDishes ();



}
