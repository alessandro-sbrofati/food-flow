package foodflow.application;

import foodflow.application.validators.IngredientValidator;
import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.in.Ingredient.*;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.InvalidDomainRuleException;
import foodflow.exceptions.ResourceNotFoundException;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@AllArgsConstructor
@Service
public class IngredientsService implements AddIngredientUseCase, DeleteIngredientUseCase, ListIngredientsUseCase, UpdateIngredientUseCase, FindIngredientByNameUseCase, FindIngredientById {

    private final IngredientsRepositoryOutPort outPort;
    private final IngredientMapper mapper;
    private final IngredientValidator validator;


    @Override
    public IngredientResponseDto createIngredient(CreateIngredientRequestDto ingredientDto) {
        if (outPort.findByName(ingredientDto.ingredientName()).isPresent()) {
            throw new DuplicatedResourceException("Dos ingredientes con el mismo nombre");
        }

        Ingredient ingredient = mapper.toEntity(ingredientDto);

        validator.validateIngredient(ingredient);
        return mapper.toResponseDto(outPort.save(ingredient));



    }

    @Override
    public void deleteIngredientById(String ingredientId) {
        outPort.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el ingrediente con id: " + ingredientId));
        outPort.deleteById(ingredientId);
    }

    @Override
    public List<IngredientResponseDto> listAll() {

        return outPort.findAll().stream().map(mapper::toResponseDto)
                .toList();


    }

    @Override
    public IngredientResponseDto updateIngredient(String ingredientId, UpdateIngredientRequestDto updateRequestDto) {

        Ingredient ingredient = outPort.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFoundException("El ingrediente con id " + ingredientId + "no fue encontrado"));

        if (!updateRequestDto.ingredientName().isEmpty()){
        outPort.findByName(updateRequestDto.ingredientName())
                        .filter(found -> !found.getIngredientId().equalsIgnoreCase(ingredientId))
                                .ifPresent(found -> {
                                    throw new DuplicatedResourceException("El nombre que colocado ya esta en uso");
                                });
        }
        mapper.updateEntityFromDto(updateRequestDto, ingredient);
        Macros macros = ingredient.getMacros();
        macros.setCalories(calculateCalories(macros));
        ingredient.setType(determineIngredientType(macros));

        validator.validateIngredient(ingredient);

       return mapper.toResponseDto(outPort.save(ingredient));



    }

    @Override
    public IngredientResponseDto findIngredientByName(String ingredientName) {


        Ingredient ingredient = outPort.findByName(ingredientName)
                .orElseThrow(() -> new ResourceNotFoundException("El ingrediente con nombre" + ingredientName + " no fue encontrado"));

        return mapper.toResponseDto(ingredient);


    }
    public IngredientResponseDto findIngredientById (String ingredientId){
        Ingredient ingredient = outPort.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFoundException("No fue encontrado el ingrediente con id: " + ingredientId));
        return mapper.toResponseDto(ingredient);
    }


    public IngredientType determineIngredientType(Macros macros) {
        if (macros == null) {
            throw new InvalidDomainRuleException("Los macros son obligatorios para determinar el tipo");
        }

        double protein = macros.getProtein();
        double carbohydrates = macros.getCarbohydrates();
        double fats = macros.getFats();

        if (protein > carbohydrates && protein > fats) {
            return IngredientType.PROTEIN;
        } else if (carbohydrates > protein && carbohydrates > fats) {
            return IngredientType.CARBOHYDRATES;
        } else {
            return IngredientType.FATS;
        }
    }

    public double calculateCalories(Macros macros) {

        double fatsCal = macros.getFats() * 9;
        double proteinCal = macros.getProtein() * 4;
        double carbohydratesCal = macros.getCarbohydrates() * 4;

        return fatsCal + proteinCal + carbohydratesCal;


    }
}

