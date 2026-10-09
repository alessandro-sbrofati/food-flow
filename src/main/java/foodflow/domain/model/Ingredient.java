package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;
import foodflow.exceptions.InvalidDomainRuleException;

public class Ingredient {
	private String  ingredientId ;
    private String ingredientName; 
    private IngredientType type; 
    private Macros macros ;
	private double grams; 




	public Ingredient(String ingredientName, Macros macros, double grams) {
		this.ingredientName = ingredientName;
		macrosSumNotSuperateGrams();
		this.macros = macros;
		this.grams = grams;
		this.type = macros.determineIngredientType();
	}

		public void macrosSumNotSuperateGrams (){
            if ((macros.getCarbohydrates() + macros.getFats() + macros.getProtein()) > grams){
				throw new InvalidDomainRuleException("Alimento con mas macronutrientes que gramos");
			}

        }

	public String getIngredientName() {
		return ingredientName;
	}




	public void setIngredientName(String ingridientName) {
		this.ingredientName = ingridientName;
	}




	public IngredientType getType() {
		return type;
	}




	public void setType(IngredientType type) {
		this.type = type;
	}




	public Macros getMacros() {
		return macros;
	}




	public void setMacros(Macros macros) {
		this.macros = macros;
	}




	public String getIngredientId() {
		return ingredientId;
	}




	public void setIngredientId(String ingredientId) {
		this.ingredientId = ingredientId;
	}



    
}
