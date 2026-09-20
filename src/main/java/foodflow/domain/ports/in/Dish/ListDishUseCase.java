package foodflow.domain.ports.in.Dish;

public interface ListDishUseCase {

    public void listAllDishes ();

    public void findById (String dishId);

}
