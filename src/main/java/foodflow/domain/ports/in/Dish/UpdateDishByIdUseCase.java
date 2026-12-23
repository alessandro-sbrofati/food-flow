package foodflow.domain.ports.in.Dish;

import foodflow.domain.dtos.dish.UpdateDishRequestDto;

public interface UpdateDishByIdUseCase {

    public void updateDishById (String dishId , UpdateDishRequestDto updateDishDto);

}
