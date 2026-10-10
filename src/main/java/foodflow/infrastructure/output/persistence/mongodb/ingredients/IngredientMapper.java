package foodflow.infrastructure.output.persistence.mongodb.ingredients;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.model.Ingredient;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface IngredientMapper {

    IngredientResponseDto toResponseDto (Ingredient entity);

    Ingredient toEntity (CreateIngredientRequestDto requestDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(UpdateIngredientRequestDto updateDto, @MappingTarget Ingredient entity);

    IngredientMongoDocument toMongoDocument (Ingredient entity);
    Ingredient toDomain (IngredientMongoDocument mongoDocument);
}
