package foodflow.application;

import foodflow.application.validators.DishValidator;
import foodflow.domain.dtos.day.CreateDayRequestDto;
import foodflow.domain.dtos.dish.CreateDishRequestDto;
import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.dtos.dish.UpdateDishRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.model.Day;
import foodflow.domain.model.Dish;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.in.Day.CreateDayUseCase;
import foodflow.domain.ports.in.Day.ListDayUseCase;
import foodflow.domain.ports.in.Dish.CreateDishUseCase;
import foodflow.domain.ports.in.Dish.DeleteDishUseCase;
import foodflow.domain.ports.in.Dish.ListDishUseCase;
import foodflow.domain.ports.in.Dish.UpdateDishByIdUseCase;
import foodflow.domain.ports.out.Dish.DishRepositoryOutPort;
import foodflow.exceptions.InvalidDomainRuleException;
import foodflow.exceptions.InvalidInputExeption;
import foodflow.exceptions.ResourceNotFound;
import foodflow.infrastructure.output.persistence.mongodb.dish.DishMapper;
import foodflow.infrastructure.output.persistence.mongodb.dish.DishMongoRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.management.relation.InvalidRoleInfoException;
import java.util.List;
@RequiredArgsConstructor
@Service
public class DishService implements CreateDishUseCase, DeleteDishUseCase, ListDishUseCase, UpdateDishByIdUseCase {

private final DishRepositoryOutPort outPort;
private final DishMapper mapper;
private final DishValidator validator;


    @Override
    public void createDish(CreateDishRequestDto dishRequestDTO) {
        Dish dish  = mapper.toDomain(dishRequestDTO);
        validator.validateDish(dish);
        List<Macros> macros = dish.getIngredients().stream().map( Ingredient::getMacros).toList();
        dish.setTotalMacrosDish(calculateTotalMacrosDish(macros));


        outPort.save(dish);

    }

    @Override
    public void deleteDishById(String dishId) {
        if ( dishId == null || dishId.isBlank() ){
            throw new InvalidInputExeption("El id no puede ser nulo o estar vacio");
        }

        Dish dish = outPort.findById(dishId).orElseThrow(() -> new ResourceNotFound("No fue encontrado el plato con id: " + dishId));

        outPort.deleteById(dishId);

    }

    @Override
    public List<DishResponseDto> listAllDishes() {

     return outPort.findAll().stream().map(mapper :: toResponseDto).toList();

    }


    @Override
    public void updateDishById(String dishId , UpdateDishRequestDto updateDishDto) {

        if (dishId == null || dishId.isBlank()){
            throw new InvalidInputExeption( "El id no puede estar vacío o ser nulo");
        }
        Dish dish = outPort.findById(dishId)
                .orElseThrow(() -> new ResourceNotFound("No fue encontrado el plato con id: " + dishId));

        mapper.updateFromDto(updateDishDto , dish);
        validator.validateDish(dish);
        Macros totalMacrosDish = calculateTotalMacrosDish(dish.getIngredients().stream().map(Ingredient::getMacros).toList());
        dish.setTotalMacrosDish(totalMacrosDish);

        outPort.save(dish);


    }


    public Macros calculateTotalMacrosDish (List<Macros> macros) {
        double totalProtein = macros.stream().mapToDouble(Macros::getProtein)
                .sum();
        double totalCarbohydrates = macros.stream().mapToDouble(Macros::getCarbohydrates)
                .sum();

        double  totalFats = macros.stream().mapToDouble(Macros::getFats)
                .sum();

        double totalCalories = totalProtein * 4 + totalCarbohydrates * 4 + totalFats * 9;


        return Macros.builder()
                .protein(totalProtein)
                .carbohydrates(totalCarbohydrates)
                .fats(totalFats)
                .calories(totalCalories)
                .build();
    }

}
