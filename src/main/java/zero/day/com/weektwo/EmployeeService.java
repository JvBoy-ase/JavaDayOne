package zero.day.com.weektwo;




import java.util.InputMismatchException;
import java.util.Scanner;


public class EmployeeService {
	Scanner scan = new Scanner(System.in);
	private EmployeeDAO employeeDAO = new EmployeeDaoImpl();
	
	
		public void processNewEmployee() {

			
			System.out.println("Welcome to Employee System Management System");
			System.out.print("Enter ID:  ");
			int sid = scan.nextInt();
			scan.nextLine();
			System.out.print("Enter Name:  ");
			String sname =scan.nextLine();
			System.out.print("Enter Position:  ");
			String spos =scan.nextLine();
			System.out.print("Enter Salary");
			float ssalary = scan.nextFloat();
			scan.nextLine();
			
			Employee newEmployee = new Employee(sid, sname, spos, ssalary);
			
			
			employeeDAO.addEmployee(newEmployee);
		}
	
	
		
		
		
		
		public void getAllEmployee() {
		     employeeDAO.showEmployee();
		     
		}
		
		
		
		
		
		public void upEmployee() {
			
			System.out.print("Enter ID:  "); 
			int id = scan.nextInt(); scan.nextLine();
			 System.out.print("Enter Name:  "); 
			 String name =scan.nextLine();
			 System.out.print("Enter Position:  ");
			 String pos =scan.nextLine();
			 System.out.print("Enter Salary");
			 float salary = scan.nextFloat();
			
			
			Employee allEmployee = new Employee(id,name,pos,salary); 
			
			employeeDAO.updateEmployee(allEmployee);
			
			 
		}
		
		public void deleteEmployee() {
			System.out.println("Delete Employee from the List");
			System.out.print("Enter ID:  ");
			int rid = scan.nextInt();
			
			employeeDAO.removeEmployee(rid);
		}
		
		public void menu() {
			while(true) {
				try{
			System.out.println("Add Employee    [1]");
			System.out.println("Show Employee   [2]");
			System.out.println("Update Employee [3]");
			System.out.println("Delete Employee [4]");
			System.out.println("Exit            [5]");
			int option = scan.nextInt();
			scan.nextLine();
			
			switch(option) {
			case 1:{
				processNewEmployee();
				break;
			}case 2:{
				getAllEmployee();
				break;
			}case 3:{
				upEmployee();
				break;
			}case 4:{
				deleteEmployee();
				break;
			}case 5:{
				System.out.println("Thank you for using me");
				return;
			}default: {
				System.out.print("Invalid key");
				break;
			}
			}
				
			}catch(InputMismatchException e) {
				System.out.println("Wrong Data type!");
				scan.next();
			
			}
			
			}
			
	
		}

}
