package foodflow.application.validators;

import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.InvalidDomainRuleException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;

@AllArgsConstructor
@Component
public class IngredientValidator {



    public void validateIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new InvalidDomainRuleException("El ingrediente no puede ser null");
        }

        validateName(ingredient.getIngredientName());
        validateGrams(ingredient.getGrams());
        validateMacros(ingredient.getMacros(), ingredient.getGrams());
    }
    private  void validateName (String name ){

        if (name == null ) {
            throw new InvalidDomainRuleException("El nombre del ingrediente no puede ser null o estar vacío");
        }

        String normalizedName = name.strip();

        if (normalizedName.length() < 2 || normalizedName.length() > 30) {
            throw new InvalidDomainRuleException("El nombre del ingrediente debe tener entre 2 y 30 caracteres");
        }

        }

        private   void  validateGrams (double grams  ){
            if (grams <= 0) {
                throw new InvalidDomainRuleException("Los gramos del ingrediente deben ser mayor o igual a cero");
            }

        }

        private void validateMacros(Macros macros, double grams ){
        if (macros == null){
            throw new InvalidDomainRuleException("Macros no puede ser null");


        }
            double protein = macros.getProtein();
            double carbohydrates = macros.getCarbohydrates();
            double fats = macros.getFats();
        if (protein < 0 || carbohydrates < 0 || fats < 0) {
                throw new InvalidDomainRuleException("Los macros no pueden ser negativos");
            }

        else if (protein  + carbohydrates  + fats  > grams){
            throw new InvalidDomainRuleException("Los macronutrientes no pueden superar la cantidad de gramos del ingrediente");
        }

        }


}