package foodflow.infrastructure.output.persistence.mongodb.dish;

import foodflow.domain.dtos.dish.CreateDishRequestDto;
import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.dtos.dish.UpdateDishRequestDto;
import foodflow.domain.model.Dish;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring " , uses = IngredientMapper.class)
public interface  DishMapper {

    Dish toDomain (CreateDishRequestDto requestDto);
    DishMongoDocument toMongoDocument (Dish entity);
    Dish entityToDomain (DishMongoDocument mongoDocument);
    DishResponseDto toResponseDto (Dish entity);
    @BeanMapping( nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto (UpdateDishRequestDto updateDishRequestDto, @MappingTarget Dish entity);



}
