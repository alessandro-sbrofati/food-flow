package foodflow.domain.ports.in.Dish;

import foodflow.domain.DTOs.DishDTOs.CreateDishRequestDTO;

public interface CreateDishUseCase {
    public void createDish (CreateDishRequestDTO dishRequestDTO); 
    

}
