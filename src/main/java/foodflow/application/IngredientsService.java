package foodflow.application;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.in.Ingredient.AddIngredientUseCase;
import foodflow.domain.ports.in.Ingredient.DeleteIngredientUseCase;
import foodflow.domain.ports.in.Ingredient.ListIngredientsUseCase;
import foodflow.domain.ports.in.Ingredient.UpdateIngredientUseCase;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.InvalidDomainRuleException;
import foodflow.exceptions.ResourceNotFound;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor

public class IngredientsService implements AddIngredientUseCase, DeleteIngredientUseCase, ListIngredientsUseCase, UpdateIngredientUseCase {

private final IngredientsRepositoryOutPort ingredientOut;
    @Override
    public void createIngredient(String ingredientName, double grams, Macros ingredientMacros) {
         if (ingredientOut.findByName(ingredientName).isPresent()){
             throw new DuplicatedResourceException("Dos ingredientes con el mismo nombre");
         };
         Ingredient ingredient = new Ingredient(ingredientName, ingredientMacros, grams);
         ingredientOut.save(ingredient);

    }

    @Override
    public void DeleteIngredientById(String ingredientId) {
        ingredientOut.findById(ingredientId).orElseThrow(()-> new ResourceNotFound("No se encontro el ingrediente con id: " + ingredientId));
        ingredientOut.deleteById(ingredientId);
    }

    @Override
    public List<IngredientResponseDto> listAll() {
        List<Ingredient> ingredients = ingredientOut.findAll();
        return ingredients.stream()
                .map(Ingredient :: )
    }

    @Override
    public void UpdateIngredient(String ingredientId) {

    }
}
