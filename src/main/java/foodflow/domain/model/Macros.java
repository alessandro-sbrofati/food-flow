package foodflow.domain.model;

public class Macros {


private double protein;
private double carbohydrates;
private double fats;
private int calories;





public Macros(double protein, double carbohydrates, double fats, int calories) {
	this.protein = protein;
	this.carbohydrates = carbohydrates;
	this.fats = fats;
	this.calories = calories;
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





public int getCalories() {
	return calories;
}





public void setCalories(int calories) {
	this.calories = calories;
}





}


