package zero.day.com.dayfour;

public class Car {
public	 String brand,color;
public int year;


Car(String brand, String color, int year){
	this.brand = brand;
	this.color = color;
	this.year = year;	
}
public void display() {
	System.out.println(brand+"," + color+"," + year);
}

}
