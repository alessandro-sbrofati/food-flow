package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDTO;

import java.util.List;

public interface ListIngredientsUseCase {

    public List<IngredientResponseDTO> listAll();

}
