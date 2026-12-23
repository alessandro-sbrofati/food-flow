package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;

public interface UpdateIngredientUseCase {
    public void updateIngredient (String ingredientId, UpdateIngredientRequestDto updateRequestDto);

}
