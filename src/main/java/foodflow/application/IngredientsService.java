package foodflow.application;

import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.in.Ingredient.AddIngredientUseCase;
import foodflow.domain.ports.in.Ingredient.DeleteIngredientUseCase;
import foodflow.domain.ports.in.Ingredient.ListIngredientsUseCase;
import foodflow.domain.ports.in.Ingredient.UpdateIngredientUseCase;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.ResourceNotFound;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMapper;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMongoDocument;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class IngredientsService implements AddIngredientUseCase, DeleteIngredientUseCase, ListIngredientsUseCase, UpdateIngredientUseCase {

    private final IngredientsRepositoryOutPort outPort;
    private final IngredientMapper mapper;


    @Override
    public void createIngredient(String ingredientName, double grams, Macros ingredientMacros) {
        if (outPort.findByName(ingredientName).isPresent()) {
            throw new DuplicatedResourceException("Dos ingredientes con el mismo nombre");
        }
        ;
        Ingredient ingredient = new Ingredient(ingredientName, ingredientMacros, grams);
        outPort.save(ingredient);

    }

    @Override
    public void DeleteIngredientById(String ingredientId) {
        outPort.findById(ingredientId).orElseThrow(() -> new ResourceNotFound("No se encontro el ingrediente con id: " + ingredientId));
        outPort.deleteById(ingredientId);
    }

    @Override
    public List<IngredientResponseDto> listAll() {

        return outPort.findAll().stream().map(mapper::toResponseDto)
                .toList();


    }

    @Override
    public void UpdateIngredient(String ingredientId, UpdateIngredientRequestDto updateRequestDto) {

        Ingredient ingredient = outPort.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFound("El ingrediente con id " + ingredientId + "no fue encontradod"));

            mapper.updateEntityFromDto(updateRequestDto, ingredient);

            outPort.save(ingredient);


    }
}

