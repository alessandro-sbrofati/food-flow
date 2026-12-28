package foodflow.domain.model;

import foodflow.domain.enums.IngredientType;
import foodflow.exceptions.InvalidDomainRuleException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Macros {

private IngredientType ingredientType;
private double protein;
private double carbohydrates;
private double fats;
private double calories;





public Macros(double protein, double carbohydrates, double fats) {
	this.protein = protein;
	this.carbohydrates = carbohydrates;
	this.fats = fats;
	this.calories = calculateCalories();
	this.ingredientType = determineIngredientType();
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


 public double calculateCalories() {
	return this.protein  * 4 + this.fats * 9 + this.carbohydrates * 4;
 }







}


