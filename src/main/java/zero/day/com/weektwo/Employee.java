package zero.day.com.weektwo;

public class Employee {
	private String name, position;
	private int id;
	private float salary;
	
	
	public Employee(int id, String name,String position,float salary) {
		this.name = name;
		this.position = position;
		this.id = id;
		this.salary = salary;
	}
	public Employee() {}
	public String getName() {
		return name;
	}
	public String getPosition() {
		return position;
	}
	public int getId() {
		return id;
	}
	public float getSalary() {
		return salary;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}

}
