package foodflow.infrastructure.input.rest;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.ports.in.Ingredient.AddIngredientUseCase;
import foodflow.domain.ports.in.Ingredient.ListIngredientsUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
@RequiredArgsConstructor
public class IngredientController {

    private final ListIngredientsUseCase listIngredients ;
    private final AddIngredientUseCase createIngredient ;

    @GetMapping
    public ResponseEntity<List<IngredientResponseDto>> listAll(){

        return ResponseEntity.ok(listIngredients.listAll());
    }

    @PostMapping
    public ResponseEntity<IngredientResponseDto> createIngredient(@Valid @RequestBody CreateIngredientRequestDto dto){
        IngredientResponseDto responseDto = createIngredient.createIngredient(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto); 
    }
}
