package foodflow.domain.validator;

import foodflow.application.IngredientsService;
import foodflow.application.validators.IngredientValidator;
import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.dtos.macros.MacrosDto;
import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.ResourceNotFoundException;
import foodflow.infrastructure.output.persistence.mongodb.ingredients.IngredientMapper;
import foodflow.infrastructure.output.persistence.mongodb.macros.MacrosMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class IngredientsServiceTest {

    private IngredientsRepositoryOutPort outPort;
    private IngredientMapper mapper;
    private IngredientsService service;

    @BeforeEach
    void setUp() {
        outPort = mock(IngredientsRepositoryOutPort.class);
        mapper = Mappers.getMapper(IngredientMapper.class);
        ReflectionTestUtils.setField(mapper, "macrosMapper", Mappers.getMapper(MacrosMapper.class));
        service = new IngredientsService(outPort, mapper, new IngredientValidator());
    }

    @Test
    void createIngredient_savesIngredient_whenRequestIsValid() {
        service.createIngredient(request());

        ArgumentCaptor<Ingredient> captor = ArgumentCaptor.forClass(Ingredient.class);
        verify(outPort).save(captor.capture());
        assertEquals("Pollo", captor.getValue().getIngredientName());
        assertEquals(20.00, captor.getValue().getMacros().getProtein());
        assertEquals(5.00, captor.getValue().getMacros().getFats());
        assertEquals(4.00, captor.getValue().getMacros().getCarbohydrates());

    }

    @Test
    void createIngredient_throws_whenNameAlreadyExists() {
        when(outPort.findByName("Pollo")).thenReturn(Optional.of(ingredient()));

        assertThrows(DuplicatedResourceException.class, () -> service.createIngredient(request()));

        verify(outPort, never()).save(any());
    }

    @Test
    void deleteIngredientById_deletes_whenIngredientExists() {
        when(outPort.findById("1")).thenReturn(Optional.of(ingredient()));

        service.deleteIngredientById("1");

        verify(outPort).deleteById("1");
    }

    @Test
    void deleteIngredientById_throws_whenIngredientDoesNotExist() {
        when(outPort.findById("1")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.deleteIngredientById("1"));

        verify(outPort, never()).deleteById(any());
    }

    @Test
    void listAll_returnsMappedIngredients() {
        Ingredient ingredient = ingredient();
        when(outPort.findAll()).thenReturn(List.of(ingredient));

        assertEquals(List.of(mapper.toResponseDto(ingredient)), service.listAll());
    }

    @Test
    void updateIngredient_updatesFieldsAndRecalculates() {
        Ingredient ingredient = ingredient();
        when(outPort.findById("1")).thenReturn(Optional.of(ingredient));


        var update = new UpdateIngredientRequestDto(
                "Arroz", 100.0, IngredientType.FATS, new MacrosDto(5.0, 30.0, 2.0));

        service.updateIngredient("1", update);

        assertEquals("Arroz", ingredient.getIngredientName());
        assertEquals(100.0, ingredient.getGrams());
        assertEquals(5.0, ingredient.getMacros().getProtein());
        assertEquals(30.0, ingredient.getMacros().getCarbohydrates());
        assertEquals(2.0, ingredient.getMacros().getFats());
        assertEquals(158.0, ingredient.getMacros().getCalories());
        assertEquals(IngredientType.CARBOHYDRATES, ingredient.getType());
        verify(outPort).save(ingredient);
    }

    @Test
    void updateIngredient_throws_whenIngredientDoesNotExist() {
        when(outPort.findById("1")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.updateIngredient("1", null));

        verify(outPort, never()).save(any());
    }

    @Test
    void findIngredientByName_returnsIngredient_whenItExists() {
        Ingredient ingredient = ingredient();
        when(outPort.findByName("Pollo")).thenReturn(Optional.of(ingredient));

        assertEquals(mapper.toResponseDto(ingredient), service.findIngredientByName("Pollo"));
    }

    @Test
    void findIngredientByName_throws_whenItDoesNotExist() {
        when(outPort.findByName("Pollo")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findIngredientByName("Pollo"));
    }

    @Test
    void updateIngredient_throws_whenIngredientsNameIsDuplicated(){
        Ingredient ingredient = ingredient();
        ingredient.setIngredientId("1");
        Ingredient ingredient2 = ingredient();
        ingredient2.setIngredientId("2");
        ingredient2.setIngredientName("Arroz");
        UpdateIngredientRequestDto update = new UpdateIngredientRequestDto("Arroz", 23, IngredientType.CARBOHYDRATES,  new MacrosDto(23, 23, 10));
        when (outPort.findById("1")).thenReturn(Optional.of(ingredient));
        when(outPort.findByName(update.ingredientName())).thenReturn(Optional.of(ingredient2));

        assertThrows(DuplicatedResourceException.class, () -> service.updateIngredient("1", update));

        verify(outPort, never()).save(any());
    }

    private CreateIngredientRequestDto request() {
        return new CreateIngredientRequestDto("Pollo", 50.0, new MacrosDto(20.0, 4.0, 5.0));
    }


    private Ingredient ingredient() {
        return new Ingredient("Pollo", new Macros(20.0, 4.0, 5.0), 50.0);
    }
}
