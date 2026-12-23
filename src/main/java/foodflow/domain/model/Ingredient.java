package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;
import foodflow.exceptions.InvalidDomainRuleException;
import lombok.Data;

@Data
public class Ingredient {
	private String  ingredientId ;
    private String ingredientName; 
    private IngredientType type; 
    private Macros macros ;
	private double grams;




	public Ingredient(String ingredientName, Macros macros, double grams) {
		this.ingredientName = ingredientName;
		this.macros = macros;
		this.grams = grams;
		this.type = macros.determineIngredientType();

	}



}










    

