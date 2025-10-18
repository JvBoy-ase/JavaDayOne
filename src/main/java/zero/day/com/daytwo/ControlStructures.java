package zero.day.com.daytwo;

public class ControlStructures {

	public void FizzBuzz() {
		int goal=100;
		for(int i = 1; i <=goal; i++ ) {
			
			
			if(i%3==0 && i%5==0) {
				System.out.println("FizzBuzz");
			}
			else if (i%5 == 0) {
				System.out.println("Buzz");
			}else if(i%3== 0) {
				System.out.println("Fizz");
			}else {
				System.out.println(i);
			}
			
		}
	}
	
}
//  Intantiate to use in Main container
//	ControlStructures cs = new ControlStructures();
//  cs.FizzBuzz();