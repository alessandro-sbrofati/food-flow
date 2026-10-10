package foodflow.infrastructure.output.persistence.mongodb.ingredients;

import foodflow.domain.model.Ingredient;
import org.springframework.data.mongodb.core.mapping.MongoId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IngredientMongoRepository extends MongoRepository <IngredientMongoDocument, String > {


    Optional<IngredientMongoDocument> findIngredientMongoDocumentByIngredientName(String ingredientName);

}
