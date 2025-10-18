package zero.day.com.weektwo;

import java.util.List;

public interface EmployeeDAO {
	void addEmployee(Employee employee);
	public List<Employee> showEmployee();
	void updateEmployee(Employee employee);
	void removeEmployee(int id);
}
