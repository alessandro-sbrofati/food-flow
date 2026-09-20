package foodflow.domain.ports.in.Dish;

import foodflow.domain.DTOs.DishDTOs.UpdateDishRequestDTO;

public interface UpdateDishByIdUseCase {

    public void updateDishById (UpdateDishRequestDTO updateDishDto);

}
