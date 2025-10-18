package zero.day.com.dayfour;

import java.util.Scanner;
public class OOPBasics extends Car {
	
	OOPBasics(String brand, String color, int year) {
		super(brand, color, year);
		// TODO Auto-generated constructor stub
	}

	public static void ask() {
		try (Scanner scan = new Scanner(System.in)) {
			System.out.println("Good Day!");		
			System.out.println("What brand of your car?");
			String bname = scan.nextLine();
			System.out.println("What color of car?");
			String cname = scan.nextLine();
			System.out.println("Year of car?");		
			int cyear = scan.nextInt();
			Car car1 = new Car(bname, cname, cyear);
			car1.display();
		}
	}
	
	
	
}
// The code below is used to call this class object
//OOPBasics.ask();