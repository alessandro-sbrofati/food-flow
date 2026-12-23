package foodflow.application;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.dtos.macros.MacrosDto;
import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.in.Ingredient.*;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.InvalidDomainRuleException;
import foodflow.exceptions.ResourceNotFound;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@AllArgsConstructor
@Service
public class IngredientsService implements AddIngredientUseCase, DeleteIngredientUseCase, ListIngredientsUseCase, UpdateIngredientUseCase, FindByNameIngredientUseCase {

    private final IngredientsRepositoryOutPort outPort;
    private final IngredientMapper mapper;


    @Override
    public void createIngredient(CreateIngredientRequestDto ingredientDto) {
        if (outPort.findByName(ingredientDto.ingredientName()).isPresent()) {
            throw new DuplicatedResourceException("Dos ingredientes con el mismo nombre");
        }

        Ingredient ingredient = mapper.toEntity(ingredientDto);
        validateIngredientParameters(ingredient);
        outPort.save(ingredient);


        }

        @Override
        public void DeleteIngredientById (String ingredientId){
            outPort.findById(ingredientId)
                    .orElseThrow(() -> new ResourceNotFound("No se encontro el ingrediente con id: " + ingredientId));
            outPort.deleteById(ingredientId);
        }

        @Override
        public List<IngredientResponseDto> listAll () {

            return outPort.findAll().stream().map(mapper::toResponseDto)
                    .toList();


        }

        @Override
        public void UpdateIngredient (String ingredientId, UpdateIngredientRequestDto updateRequestDto){

            Ingredient ingredient = outPort.findById(ingredientId)
                    .orElseThrow(() -> new ResourceNotFound("El ingrediente con id " + ingredientId + "no fue encontrado"));

            mapper.updateEntityFromDto(updateRequestDto, ingredient);

            validateIngredientParameters(ingredient);



        }

        @Override
        public IngredientResponseDto FindIngredientByName (String ingredientName){


            Ingredient ingredient = outPort.findByName(ingredientName)
                    .orElseThrow(() -> new ResourceNotFound("El ingrediente con nombre" + ingredientName + " no fue encontrado"));

            return mapper.toResponseDto(ingredient);


        }

    public void validateIngredientParameters(Ingredient ingredient) {
        if (ingredient == null) {
            throw new InvalidDomainRuleException("El ingrediente no puede ser null");
        }

        String name = ingredient.getIngredientName();
        if (name == null || name.isBlank()) {
            throw new InvalidDomainRuleException("El nombre del ingrediente no puede ser null o estar vacío");
        }

        String normalizedName = name.strip();
        if (normalizedName.length() < 2 || normalizedName.length() > 30) {
            throw new InvalidDomainRuleException("El nombre del ingrediente debe tener entre 2 y 30 caracteres");
        }

        if (ingredient.getGrams() < 0) {
            throw new InvalidDomainRuleException("Los gramos del ingrediente deben ser mayor o igual a cero");
        }
    }
}

