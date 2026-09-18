package foodflow.domain.model;

import java.util.ArrayList;
import java.util.List;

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



	public String getDishName() {
		return dishName;
	}




	public void setDishName(String dishName) {
		this.dishName = dishName;
	}




	public List<Ingredient> getIngredients() {
		return ingredients;
	}




	public void setIngredients(List<Ingredient> ingredients) {
		this.ingredients = ingredients;
	}




	public Macros getTotalMacrosDish() {
		return totalMacrosDish;
	}




	public void setTotalMacrosDish(Macros totalMacrosDish) {
		this.totalMacrosDish = totalMacrosDish;
	}



	public String getDishId() {
		return dishId;
	}



	public void setDishId(String dishId) {
		this.dishId = dishId;
	} 


    




}
