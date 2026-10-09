package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Macros {

private IngredientType ingredientType;
private double protein;
private double carbohydrates;
private double fats;
private double calories;





public Macros(double protein, double carbohydrates, double fats, Double calories) {
	this.protein = protein;
	this.carbohydrates = carbohydrates;
	this.fats = fats;
	this.calories = calories;
}


 public IngredientType determineIngredientType () {
	 if (this.protein > this.carbohydrates && this.protein > this.fats ) {
		 return IngredientType.PROTEIN;
	 } else if (this.carbohydrates > this.protein && this.carbohydrates > this.fats) {
		 return  IngredientType.CARBOHYDRATES;
	 }
	 else {
		 return IngredientType.FATS;
	 }
 }


public double getProtein() {
	return protein;
}





public void setProtein(double protein) {
	this.protein = protein;
}





public double getCarbohydrates() {
	return carbohydrates;
}





public void setCarbohydrates(double carbohydrates) {
	this.carbohydrates = carbohydrates;
}





public double getFats() {
	return fats;
}





public void setFats(double fats) {
	this.fats = fats;
}





public double getCalories() {
	return calories;
}





public void setCalories(double calories) {
	this.calories = calories;
}





}


