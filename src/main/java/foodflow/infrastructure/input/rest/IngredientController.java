package foodflow.infrastructure.input.rest;

import foodflow.domain.dtos.ingredient.CreateIngredientRequestDto;
import foodflow.domain.dtos.ingredient.IngredientResponseDto;
import foodflow.domain.dtos.ingredient.UpdateIngredientRequestDto;
import foodflow.domain.model.Ingredient;
import foodflow.domain.ports.in.Ingredient.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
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
    private final FindIngredientById findIngredientById;
    private final DeleteIngredientUseCase deleteIngredientById;
    private final UpdateIngredientUseCase updateIngredientById;
    private final FindIngredientByNameUseCase findIngredientByName;

    @GetMapping
    public ResponseEntity<List<IngredientResponseDto>> listAll(){

        return ResponseEntity.ok(listIngredients.listAll());
    }

    @PostMapping
    public ResponseEntity<IngredientResponseDto> createIngredient (@Valid @RequestBody CreateIngredientRequestDto dto){
        IngredientResponseDto responseDto = createIngredient.createIngredient(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }


    @GetMapping("/{ingredientId}")
    public ResponseEntity<IngredientResponseDto> findIngredientById ( @PathVariable  @Pattern(regexp = "^[a-fA-F0-9]{24}$", message = "El id no es válido") String ingredientId){

        return  ResponseEntity.ok(findIngredientById.findIngredientById(ingredientId));

    }


    @DeleteMapping("/{ingredientId}")
    public ResponseEntity<Void> deleteIngredient (@PathVariable String ingredientId){
        deleteIngredientById.deleteIngredientById(ingredientId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{ingredientId}")
    public ResponseEntity<IngredientResponseDto> updateIngredient(  @PathVariable String ingredientId , @Valid @RequestBody UpdateIngredientRequestDto updateRequestDto){

        return  ResponseEntity.ok(updateIngredientById.updateIngredient(ingredientId, updateRequestDto));
    }

    @GetMapping("/search")
    public ResponseEntity<IngredientResponseDto> findIngredientByName (@RequestParam String ingredientName){

        return ResponseEntity.ok(findIngredientByName.findIngredientByName(ingredientName));
    }

}
