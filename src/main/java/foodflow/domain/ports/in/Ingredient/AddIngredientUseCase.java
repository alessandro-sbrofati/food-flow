package foodflow.domain.ports.in.Ingredient;

import foodflow.domain.model.Macros;

public interface AddIngredientUseCase {
    public void createIngredient  (String IngredientName, double grams, Macros IngredientMacros) ;

}
