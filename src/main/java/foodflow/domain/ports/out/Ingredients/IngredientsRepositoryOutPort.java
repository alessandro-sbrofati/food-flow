package foodflow.domain.ports.out.Ingredients;
import foodflow.domain.model.Ingredient;
import java.util.List;
import java.util.Optional;

public interface IngredientsRepositoryOutPort {

Ingredient save (Ingredient ingredient); 
void deleteById (String ingredientId);
List<Ingredient> findAll  (); 
Optional<Ingredient> findById (String ingredientId);
Optional<Ingredient> findByName (String ingredientName);

}
