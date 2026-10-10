package foodflow.infrastructure.output.persistence.mongodb.ingredients;

import com.mongodb.client.MongoClient;
import foodflow.domain.model.Ingredient;
import foodflow.domain.ports.out.Ingredients.IngredientsRepositoryOutPort;
import lombok.AllArgsConstructor;
import org.springframework.data.mongodb.core.MongoAction;
import org.springframework.data.mongodb.core.mapping.MongoId;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
@Repository
@AllArgsConstructor
public class IngredientMongoRepositoryAdapter implements IngredientsRepositoryOutPort  {

    private final IngredientMongoRepository mongoRepository;
    private final IngredientMapper mapper;


    @Override
    public Ingredient save(Ingredient ingredient) {

        IngredientMongoDocument mongoDocument = mapper.toMongoDocument(ingredient);
       IngredientMongoDocument save =  mongoRepository.save(mongoDocument);


        return mapper.toDomain(save);
    }

    @Override
    public void deleteById(String ingredientId) {

      mongoRepository.deleteById(ingredientId);


    }

    @Override
    public List<Ingredient> findAll() {

        return mongoRepository.findAll().stream()
                .map(mapper :: toDomain )
                .toList();
    }

    @Override
    public Optional<Ingredient> findById(String ingredientId) {


        return  mongoRepository.findById(ingredientId).map(mapper :: toDomain);

    }

    @Override
    public Optional<Ingredient> findByName(String ingredientName) {


       return mongoRepository.findIngredientMongoDocumentByIngredientName(ingredientName).map(mapper :: toDomain);
    }
}
