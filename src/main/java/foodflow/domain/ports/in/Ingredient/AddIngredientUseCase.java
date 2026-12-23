package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.model.Macros;

public interface AddIngredientUseCase {
    public void createIngredient  (CreateIngredientRequestDto ingredientRequestDto) ;

}
