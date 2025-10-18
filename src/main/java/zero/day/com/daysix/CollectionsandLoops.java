package zero.day.com.daysix;

import java.util.ArrayList;

public class CollectionsandLoops extends Employee {
	
	
	public void listemployee(){
	ArrayList <Object> names = new ArrayList<>();
	names.add("Jayvee Loyogoy");
	names.add("Roc Feliciano");
	names.add("Henry Loyogoy");
	
	System.out.println(names);//[Jayvee Loyogoy, Roc Feliciano, Henry Loyogoy]
	
	System.out.println(names.remove(1)); //out Roc
	System.out.println(names); //[Jayvee Loyogoy, Henry Loyogoy]
	System.out.println("How many employees? "+ names.size());
	
	
	
	for(Object i:names) {
		System.out.println(i);		//Jayvee Loyogoy
									//Henry Loyogoy
		

	}
	
	System.out.println(names.contains("Jayvee Loyogoy"));//true
	System.out.println(names.contains("Roc Feliciano"));//false
	
	
	System.out.println(names.isEmpty()); // false
	
	names.clear();
	System.out.println(names.isEmpty()); // true

	
	
	}
	
}
// this code used in main container
//CollectionsandLoops cl = new CollectionsandLoops();
//	cl.listemployee();
