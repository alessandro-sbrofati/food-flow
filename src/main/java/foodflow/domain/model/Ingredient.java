package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;
public class Ingredient {
	private String  ingredientId ;
    private String ingridientName; 
    private IngredientType type; 
    private Macros macros ;




    public Ingredient (String ingredientName , double grams , IngredientType type, Macros macros, String ingredientId) {
		this.ingredientId = ingredientId; 
        this.ingridientName = ingredientName; 
        this.type = type; 
        this.macros = macros; 
    }




	public String getIngridientName() {
		return ingridientName;
	}




	public void setIngridientName(String ingridientName) {
		this.ingridientName = ingridientName;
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
