package foodflow.application.validators;

import foodflow.domain.model.Dish;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.exceptions.InvalidDomainRuleException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
@RequiredArgsConstructor
public class DishValidator {
    private final IngredientValidator ingredientValidator;
    public void validateDish (Dish dish ){
        validateDishName(dish.getDishName());
        validateIngredients(dish.getIngredients());
    }


    private void validateDishName (String dishName ){

        if (dishName == null || dishName.length() < 3 || dishName.length() > 30 ){
            throw new InvalidDomainRuleException("El nombre tiene que tener entre 3 y 30 caracteres");

        }
    }

    private void validateIngredients (List<Ingredient> ingredients) {

        if (ingredients.isEmpty()){
            throw new InvalidDomainRuleException("Un plato debe tener al menos un ingrediente");
        }

        ingredients.forEach(ingredientValidator :: validateIngredient);
    }





}




