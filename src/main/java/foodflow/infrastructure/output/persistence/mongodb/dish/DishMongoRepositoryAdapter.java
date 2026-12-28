package foodflow.infrastructure.output.persistence.mongodb.dish;

import foodflow.domain.model.Dish;
import foodflow.domain.ports.out.Dish.DishRepositoryOutPort;
import foodflow.exceptions.DuplicatedResourceException;
import foodflow.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class DishMongoRepositoryAdapter implements DishRepositoryOutPort {
    private DishMongoRepository mongoRepository;
    private DishMapper mapper;
    @Override
    public Dish save(Dish dish) {

        if (mongoRepository.findDishMongoDocumentByDishName(dish.getDishName()).isPresent()){
            throw new DuplicatedResourceException("Plato con el mismo nombre existente");

        }

        mongoRepository.save(mapper.toMongoDocument(dish));
        return dish;
    }

    @Override
    public void deleteById(String dishId) {
        mongoRepository.findById(dishId).orElseThrow( () -> new ResourceNotFoundException("No se ha encontrado el plato con id " + dishId));

        mongoRepository.deleteById(dishId);
    }

    @Override
    public List<Dish> findAll() {
       return  mongoRepository.findAll().stream().
               map( mapper :: entityToDomain )
               .toList();
    }

    @Override
    public Optional<Dish> findById(String dishId) {

        return mongoRepository.findById(dishId).map(mapper :: entityToDomain);

    }

    @Override
    public Optional<Dish> findByName(String dishName) {
        return mongoRepository.findDishMongoDocumentByDishName(dishName);
    }
}
