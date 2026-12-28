package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;

public interface FindIngredientById {

    public IngredientResponseDto findIngredientById(String ingredientId);
}
