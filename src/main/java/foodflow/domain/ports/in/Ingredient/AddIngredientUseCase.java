package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;

public interface AddIngredientUseCase {
    public IngredientResponseDto createIngredient  (CreateIngredientRequestDto ingredientRequestDto) ;

}
