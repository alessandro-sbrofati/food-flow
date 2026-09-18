package foodflow.domain.model; 

import java.util.ArrayList;

import java.util.List;


public class Day {
	private String dayId ; 
    private String name; 
    private List<Dish> foods = new ArrayList<>();
    private Macros totalDailyMacros ;

    
	public Day(String name, List<Dish> foods, Macros totalDailyMacros , String dayId) {
		this.dayId = dayId;
		this.name = name;
		this.foods = foods;
		this.totalDailyMacros = totalDailyMacros;
	}

	


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public List<Dish> getFoods() {
		return foods;
	}


	public void setFoods(List<Dish> foods) {
		this.foods = foods;
	}


	public Macros getTotalDailyMacros() {
		return totalDailyMacros;
	}


	public void setTotalDailyMacros(Macros totalDailyMacros) {
		this.totalDailyMacros = totalDailyMacros;
	}




	public String getDayId() {
		return dayId;
	}




	public void setDayId(String dayId) {
		this.dayId = dayId;
	} 


    


}
// 