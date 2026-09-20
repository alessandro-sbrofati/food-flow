package foodflow.domain.ports.in.Dish;

import java.util.List;

import foodflow.domain.model.Ingredient;

public interface CreateDishUseCase {
    public void createDish (String dishName, List<Ingredient> ingredients ,double totalDailyMacros ); 
    

}
