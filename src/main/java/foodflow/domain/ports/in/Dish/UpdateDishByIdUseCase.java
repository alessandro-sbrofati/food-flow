package foodflow.domain.ports.in.Dish;

import foodflow.domain.dtos.dish.UpdateDishRequestDTO;

public interface UpdateDishByIdUseCase {

    public void updateDishById (UpdateDishRequestDTO updateDishDto);

}
