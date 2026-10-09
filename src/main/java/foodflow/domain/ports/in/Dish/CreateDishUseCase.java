package foodflow.domain.ports.in.Dish;

import foodflow.domain.dtos.dish.CreateDishRequestDto;

public interface CreateDishUseCase {
    public void createDish (CreateDishRequestDto dishRequestDTO);
    

}
