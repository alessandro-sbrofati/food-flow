package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;

import java.util.List;

public interface ListIngredientsUseCase {

    public List<IngredientResponseDto> listAll();

}
