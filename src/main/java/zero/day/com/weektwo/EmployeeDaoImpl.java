package zero.day.com.weektwo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDAO {
	
	@Override
	public void addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		try (Connection connect = DBUtil.getConnection()){
			
			String sql ="INSERT INTO employees(id,name,position,salary) VALUES (?, ?, ?,?)";
			
			PreparedStatement ptsm =connect.prepareStatement(sql);
			
			ptsm.setInt(1, employee.getId());
			ptsm.setString(2, employee.getName());
			ptsm.setString(3, employee.getPosition());
			ptsm.setFloat(4, employee.getSalary());
			
			ptsm.execute();
			
		
		
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<Employee> showEmployee() {
		ArrayList<Employee> employees = new ArrayList<>();
		
		try (Connection connect = DBUtil.getConnection()){
			String sql = "SELECT id, name, position, salary FROM employees";
			PreparedStatement stmt =connect.prepareStatement(sql);
			
			System.out.printf("%-15s | %-25s | %-25s | %-10s%n", "ID", "Name", "Position", "Salary");
			System.out.println("----------------------------------------------------------------------------");
			ResultSet rs =stmt.executeQuery();
			while(rs.next()) {
			int lid = rs.getInt(1);
			String lname = rs.getString(2);
			String lpos = rs.getString(3);
			float lsalary = rs.getFloat(4);

			employees.add(new Employee(lid, lname, lpos, lsalary));
		

			System.out.printf("%-15d | %-25s | %-25s | %-10.2f%n", lid, lname, lpos, lsalary);
			
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// TODO Auto-generated method stub
		return employees;
	}

	@Override
	public void updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		try (Connection connection = DBUtil.getConnection()){
			String sql = "UPDATE  employees SET name =?,position =? ,salary =? WHERE id = ?";
		PreparedStatement ps =	connection.prepareStatement(sql);
	
		
	
		ps.setString(1, employee.getName());
		ps.setString(2, employee.getPosition());
		ps.setFloat(3, employee.getSalary());
		ps.setInt(4, employee.getId());
		
		ps.executeUpdate();
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void removeEmployee(int id) {
		// TODO Auto-generated method stub
		
		try (Connection connect = DBUtil.getConnection()){
			String sql = "DELETE FROM employees WHERE id = ?";
			PreparedStatement ps =connect.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}



}
