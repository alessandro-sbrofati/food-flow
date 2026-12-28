package foodflow.domain.validator;

import foodflow.application.DishService;
import foodflow.application.validators.DishValidator;
import foodflow.application.validators.IngredientValidator;
import foodflow.domain.dtos.dish.CreateDishRequestDto;
import foodflow.domain.dtos.dish.DishResponseDto;
import foodflow.domain.dtos.dish.UpdateDishRequestDto;
import foodflow.domain.model.Dish;
import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import foodflow.domain.ports.out.Dish.DishRepositoryOutPort;
import foodflow.exceptions.InvalidDomainRuleException;
import foodflow.exceptions.InvalidInputExeption;
import foodflow.exceptions.ResourceNotFoundException;
import foodflow.infrastructure.output.persistence.mongodb.dish.DishMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class DishServiceTest {

    private DishRepositoryOutPort outPort;
    private DishMapper mapper;
    private DishService service;

    @BeforeEach
    void setUp() {
        outPort = mock(DishRepositoryOutPort.class);
        mapper = mock(DishMapper.class);
        service = new DishService(outPort, mapper, new DishValidator(new IngredientValidator()));
    }

    @Test
    void createDish_calculatesTotalsAndSaves() {
        var request = new CreateDishRequestDto("Bowl", List.of());
        Dish dish = validDish();
        when(mapper.toDomain(request)).thenReturn(dish);

        service.createDish(request);

        assertTotals(dish);
        verify(outPort).save(dish);
    }

    @Test
    void createDish_throws_whenDishHasNoIngredients() {
        var request = new CreateDishRequestDto("Bowl", List.of());
        Dish dish = validDish();
        when(dish.getIngredients()).thenReturn(List.of());
        when(mapper.toDomain(request)).thenReturn(dish);

        assertThrows(InvalidDomainRuleException.class, () -> service.createDish(request));

        verify(outPort, never()).save(any());
    }

    @Test
    void deleteDishById_deletes_whenDishExists() {
        Dish dish = validDish();
        when(outPort.findById("1")).thenReturn(Optional.of(dish));

        service.deleteDishById("1");

        verify(outPort).deleteById("1");
    }

    @Test
    void deleteDishById_throws_whenDishDoesNotExist() {
        when(outPort.findById("1")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.deleteDishById("1"));

        verify(outPort, never()).deleteById(any());
    }

    @Test
    void deleteDishById_throws_whenIdIsBlank() {
        assertThrows(InvalidInputExeption.class, () -> service.deleteDishById(" "));
    }

    @Test
    void listAllDishes_returnsMappedDishes() {
        Dish dish = validDish();
        var response = new DishResponseDto("1", "Bowl", List.of(), null);
        when(outPort.findAll()).thenReturn(List.of(dish));
        when(mapper.toResponseDto(dish)).thenReturn(response);

        assertEquals(List.of(response), service.listAllDishes());
    }

    @Test
    void updateDishById_recalculatesTotalsAndSaves() {
        var update = new UpdateDishRequestDto("Bowl", List.of());
        Dish dish = validDish();
        when(outPort.findById("1")).thenReturn(Optional.of(dish));

        service.updateDishById("1", update);

        verify(mapper).updateFromDto(update, dish);
        assertTotals(dish);
        verify(outPort).save(dish);
    }

    @Test
    void updateDishById_throws_whenDishDoesNotExist() {
        when(outPort.findById("1")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.updateDishById("1", null));

        verify(outPort, never()).save(any());
    }

    @Test
    void updateDishById_throws_whenIdIsBlank() {
        assertThrows(InvalidInputExeption.class, () -> service.updateDishById(" ", null));
    }

    private Dish validDish() {
        Dish dish = mock(Dish.class);
        when(dish.getDishName()).thenReturn("Bowl");
        when(dish.getIngredients()).thenReturn(List.of(
                new Ingredient("Pollo", new Macros(20.0, 4.0, 5.0), 50.0),
                new Ingredient("Arroz", new Macros(2.0, 30.0, 1.0), 100.0)));
        return dish;
    }

    private void assertTotals(Dish dish) {
        ArgumentCaptor<Macros> captor = ArgumentCaptor.forClass(Macros.class);
        verify(dish).setTotalMacrosDish(captor.capture());
        Macros total = captor.getValue();
        assertEquals(22.0, total.getProtein());
        assertEquals(34.0, total.getCarbohydrates());
        assertEquals(6.0, total.getFats());
        assertEquals(278.0, total.getCalories());
    }
}
