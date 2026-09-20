package foodflow.domain.model;

import java.util.ArrayList; 
import java.util.List; 

public class Week {
    private String weekname; 
    private List<Day> weekDays = new ArrayList<>() ; 
    private Macros totalWeeklyMacros;

    
	public Week(String weekname, List<Day> weekDays, Macros totalWeeklyMacros) {
		this.weekname = weekname;
		this.weekDays = weekDays;
		this.totalWeeklyMacros = totalWeeklyMacros;
	}


	public String getWeekname() {
		return weekname;
	}


	public void setWeekname(String weekname) {
		this.weekname = weekname;
	}




	public Macros getTotalWeeklyMacros() {
		return totalWeeklyMacros;
	}


	public void setTotalWeeklyMacros(Macros totalWeeklyMacros) {
		this.totalWeeklyMacros = totalWeeklyMacros;
	}


	public List<Day> getWeekDays() {
		return weekDays;
	}


	public void setWeekDays(List<Day> weekDays) {
		this.weekDays = weekDays;
	} 

    


}
