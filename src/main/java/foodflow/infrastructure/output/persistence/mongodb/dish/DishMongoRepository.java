package foodflow.infrastructure.output.persistence.mongodb.dish;

import foodflow.domain.model.Dish;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DishMongoRepository extends MongoRepository<DishMongoDocument, String> {



    Optional<Dish> findDishMongoDocumentByDishName(String dishName);



}
