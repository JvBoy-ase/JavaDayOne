package zero.day.com;







import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import zero.day.com.weektwo.EmployeeService;





@SpringBootApplication
public class JavaDayOneApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaDayOneApplication.class, args);
	
		
		
		
		EmployeeService asa = new EmployeeService();
		asa.menu();
		
		
		
		
		
		
		
		
	}

}
