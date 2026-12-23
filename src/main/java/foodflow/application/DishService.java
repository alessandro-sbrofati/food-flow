package foodflow.application;

import foodflow.domain.dtos.day.CreateDayRequestDto;
import foodflow.domain.dtos.dish.CreateDishRequestDto;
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
import foodflow.infrastructure.output.persistence.mongodb.dish.DishMapper;
import foodflow.infrastructure.output.persistence.mongodb.dish.DishMongoRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import javax.management.relation.InvalidRoleInfoException;
import java.util.List;

public class DishService implements CreateDishUseCase, DeleteDishUseCase, ListDishUseCase, UpdateDishByIdUseCase {

private DishRepositoryOutPort outPort;
private DishMapper mapper;


    @Override
    public void createDish(CreateDishRequestDto dishRequestDTO) {
        Dish plate  = mapper.toDomain(dishRequestDTO);



    }

    @Override
    public void deleteDishById(String dishId) {

    }

    @Override
    public void listAllDishes() {

    }


    @Override
    public void updateDishById(UpdateDishRequestDto updateDishDto) {

    }


    public void validateDishParameters (String dishName , List<Ingredient> ingredients)  {

        if (dishName.length() < 3 || dishName.length() > 30 ){
            throw new InvalidDomainRuleException("El nombre tiene que tener entre 3 y 30 caracteres");

        }

        List<Macros> macros = ingredients.stream()
                .map(Ingredient::getMacros)
                .toList();






//        @Size(min = 3, max = 30, message = "Minimo 3 caracteres y Maximo 30")
//        @NotBlank(message = "Coloca un nombre al plato")
//        String dishName,
//        @NotEmpty(message = "El plato necesita al menos un ingrediente")
//        List<IngredientResponseDto> ingredietnList

           //  Ingredient -> Macros

//        private double protein;
//        private double carbohydrates;
//        private double fats;
//        private double calories;
    }

    public void validateTotalMacrosCalories (Macros macros){

    }
}
