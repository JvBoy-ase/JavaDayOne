package zero.day.com.dayseven;

public class Student {
	 public int getId() {
		return id;
	}





	public String getName() {
		return name;
	}





	public String getCourse() {
		return course;
	}





	public void setId(int id) {
		this.id = id;
	}





	public void setName(String name) {
		this.name = name;
	}





	public void setCourse(String course) {
		this.course = course;
	}





	private int id;
	 private String name, course;
	 
	 
	 
	 
	
	public Student(int id, String name, String course) {
		
		this.id = id;
		this.name = name;
		this.course = course;
	}


	public void ListofStudent() {
		System.out.println("Student Id:" + name);
		System.out.println("Name: " + id);
		System.out.println("Course: "+ course);
	}
	
	
	

}
