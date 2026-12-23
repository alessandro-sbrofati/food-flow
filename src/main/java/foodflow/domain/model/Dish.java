package foodflow.domain.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data
public class Dish {
	private String  dishId; 
    private String dishName;
    private List<Ingredient> ingredients = new ArrayList<>(); 
    private Macros totalMacrosDish ;



    
	public Dish(String dishName, List<Ingredient> ingredients, Macros totalMacrosDish, String dishId) {
		this.dishId = dishId;
		this.dishName = dishName;
		this.ingredients = ingredients;
		this.totalMacrosDish = totalMacrosDish;
	}





    




}
