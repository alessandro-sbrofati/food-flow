package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;
public class Ingredient {
	private String  ingredientId ;
    private String ingredientName; 
    private IngredientType type; 
    private Macros macros ;
	private double grams; 




    public Ingredient (String ingredientName , double grams , IngredientType type, Macros macros, String ingredientId) {
		this.ingredientId = ingredientId; 
        this.ingredientName = ingredientName; 
        this.type = type; 
        this.macros = macros; 
		this.grams = grams; 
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
