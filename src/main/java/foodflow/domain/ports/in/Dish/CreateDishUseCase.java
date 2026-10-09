package foodflow.domain.ports.in.Dish;

import foodflow.domain.dtos.dish.CreateDishRequestDTO;

public interface CreateDishUseCase {
    public void createDish (CreateDishRequestDTO dishRequestDTO); 
    

}
