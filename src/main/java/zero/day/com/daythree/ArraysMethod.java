package zero.day.com.daythree;

public class ArraysMethod {

public static double getAverage(int[] numbers) {
	if(numbers == null || numbers.length == 0) {
		return 0.0;
	}
	int sum = 0;
	for(int number:numbers) {
		sum += number;
	}
	return(double) sum / numbers.length;
	
	
}

}
/*this code to call method in main container
 * int[] data = {10, 20, 30, 40, 50};
 * 
 * // Call the getAverage method double average = getAverage(data);
 * 
 * // Print the result System.out.println("The average is: " + average); }
 */


/*
 * 
 * int[] data = {10, 20, 30, 40, 50};
 *  ArraysMethod.getAverage(data);
 * 
 *get Average method 
 * double average = ArraysMethod.getAverage(data);
 * 
 * Print the result
 *  System.out.println("The average is: " + average);
 * 
 */