package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.model.Ingredient;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface FindByNameIngredientUseCase {


    public IngredientResponseDto findIngredientByName (String ingredientName);
}
