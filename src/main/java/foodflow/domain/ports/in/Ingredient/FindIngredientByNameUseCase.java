package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;

public interface FindIngredientByNameUseCase {


    public IngredientResponseDto findIngredientByName (String ingredientName);
}
