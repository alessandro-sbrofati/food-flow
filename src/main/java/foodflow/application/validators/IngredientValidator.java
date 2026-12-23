package foodflow.application.validators;

import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.exceptions.InvalidDomainRuleException;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;

@Component
public class IngredientValidator {


    public void validateIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new InvalidDomainRuleException("El ingrediente no puede ser null");
        }

        validateName(ingredient.getIngredientName());
        validateGrams(ingredient.getGrams());
        validateMacros(ingredient.getMacros());
    }
    private  void validateName (String name ){

        if (name == null || name.isBlank()) {
            throw new InvalidDomainRuleException("El nombre del ingrediente no puede ser null o estar vacío");
        }

        String normalizedName = name.strip();

        if (normalizedName.length() < 2 || normalizedName.length() > 30) {
            throw new InvalidDomainRuleException("El nombre del ingrediente debe tener entre 2 y 30 caracteres");
        }
        }

        private   void  validateGrams (double grams  ){
            if (grams < 0) {
                throw new InvalidDomainRuleException("Los gramos del ingrediente deben ser mayor o igual a cero");
            }
        }

        private void validateMacros(Macros macros){
            if (macros.getProtein() < 0 || macros.getCarbohydrates() < 0 || macros.getFats() < 0) {
                throw new InvalidDomainRuleException("Los macros no pueden ser negativos");
            }
        }


}