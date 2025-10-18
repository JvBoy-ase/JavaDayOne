package zero.day.com.dayseven;


import java.util.Scanner;

public class LogicFunction implements StudentFunction{
	 private Scanner scan = new Scanner(System.in);
	@Override
	public void addStudent() {
		// TODO Auto-generated method stub
		
			
		
			
			
			System.out.print("Student Id    :");
			int sId = scan.nextInt();
			scan.nextLine();
			System.out.print("Student Name  :");
			String sName = scan.nextLine();
			System.out.print("Course        :");
			String sCourse = scan.nextLine();
			
			
			students.add(new Student(sId,sName , sCourse));
			
			System.out.println("Student Susccessfully Created!" );
			
	}

	@Override
	public void listStudent() {
		// TODO Auto-generated method stub
		System.out.println("\n");
		for(Student ls:students) {
			ls.ListofStudent();
			
		}
		
	}

	@Override
	public void removeStudent() {
		// TODO Auto-generated method stub
		System.out.println("\n");
		System.out.print("Index of student:  ");
		int sIndex = scan.nextInt();
		 Student removedStudent = students.remove(sIndex);
		System.out.println("Removed: " + removedStudent);
		
	}

	@Override
	public void exit() {
		// TODO Auto-generated method stub
		return;
			
		}

	@Override
	public void options() {
		// TODO Auto-generated method stub
		int command;
		try (Scanner option = new Scanner(System.in)){
		
		while(true) {
		System.out.println("\n\n");
		System.out.println("Welcome to Student Management System!");
		System.out.println("Add Student       [1]");
		System.out.println("List of Student   [2]");
		System.out.println("Remove Student    [3]");
		System.out.println("Exit              [4]");
		 command = scan.nextInt();
		scan.nextLine();
		
		
		switch(command){
			
		case 1:{
			addStudent();
			break;
			
		}
		case 2:{
			listStudent();
			break;
		}
		case 3:
		{
			removeStudent();
			break;
		}
		case 4:{
			exit();
			
		} default: {
            System.out.println("Invalid command. Please try again.");
        }
		}
		}
		}
	}
	}
	

//	LogicFunction lf = new LogicFunction();
//	lf.options();
