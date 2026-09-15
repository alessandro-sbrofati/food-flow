package foodflow.domain.model;

import java.util.ArrayList; 
import java.util.List; 

public class Week {
    private String weekname; 
    private List<Dish> weeklyMealPlan = new ArrayList<>() ; 
    private Macros totalWeeklyMacros;

    
	public Week(String weekname, List<Dish> weeklyMealPlan, Macros totalWeeklyMacros) {
		this.weekname = weekname;
		this.weeklyMealPlan = weeklyMealPlan;
		this.totalWeeklyMacros = totalWeeklyMacros;
	}


	public String getWeekname() {
		return weekname;
	}


	public void setWeekname(String weekname) {
		this.weekname = weekname;
	}


	public List<Dish> getWeeklyMealPlan() {
		return weeklyMealPlan;
	}


	public void setWeeklyMealPlan(List<Dish> weeklyMealPlan) {
		this.weeklyMealPlan = weeklyMealPlan;
	}


	public Macros getTotalWeeklyMacros() {
		return totalWeeklyMacros;
	}


	public void setTotalWeeklyMacros(Macros totalWeeklyMacros) {
		this.totalWeeklyMacros = totalWeeklyMacros;
	} 

    


}
