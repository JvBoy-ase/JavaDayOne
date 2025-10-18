package zero.day.com.dayone;

import java.util.Scanner;

public class JavaBasic {

	public void javaBasic() {
		
		try (Scanner scan = new Scanner(System.in)){
		
		System.out.print("Who are you?");
		String name = scan.nextLine();
		
		System.out.print("Your Age?");
		int age = scan.nextInt();
		scan.nextLine(); 
		
		System.out.print("Where you from hommie?");
		String address = scan.nextLine();
		
		System.out.println("Hello " + name + "! you are "+ age + " and live in " + address );
		System.out.printf("Hello %s! you are %d and live in %s", name,age,address);
	}
	}
	
}
//this is to be use intatiate in main container
//JavaBasic jb = new JavaBasic();
//jb.javaBasic();