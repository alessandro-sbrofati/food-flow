package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;

public interface UpdateIngredientUseCase {
    public IngredientResponseDto updateIngredient (String ingredientId, UpdateIngredientRequestDto updateRequestDto);

}
