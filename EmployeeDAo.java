package employee_management;
import java.sql.*;
public class EmployeeDAo {
	//Add employee method	
	public void addEmployee(Employee e) throws Exception {
		Connection con=DBConnection.getConnection();
		String q="insert into employees values(?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setInt(1, e.id);
		ps.setString(2, e.name);
		ps.setDouble(3, e.salary);
		ps.setString(4, e.dept);
		ps.executeUpdate();
		con.close();
		System.out.println("Employee added successfully");
		
	}
	//View employee method
	public void viewEmployees() throws Exception{
		Connection con =DBConnection.getConnection();
		String q="select*from employees";
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(q);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "
					+rs.getString(2)+" "+rs.getDouble(3)+" "+rs.getString(4));
		}
		con.close();
	}
	//Delete employee method
	public void deleteEmployee(int id) throws Exception {
		Connection con=DBConnection.getConnection();
		String q="delete from employees where emp_id=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setInt(1,id);
		ps.executeUpdate();
		con.close();
		System.out.println("employee deleted");
		
	}
	//Update employee method
	public void updateEmployee(Employee e) throws Exception {
		Connection con=DBConnection.getConnection();
		String q="update employees set emp_name=? ,emp_salary=? ,emp_dept=? where Emp_id=? ";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setString(1,e.name);
		ps.setDouble(2,e.salary);
		ps.setString(3,e.dept);
		ps.setInt(4,e.id);
		int rows=ps.executeUpdate();
		if(rows>0) {
		System.out.println("Updated successfully");
		}
		else {
			System.out.println("Employee id not found");
		}
		con.close();
		}
	//Search employee method
	public void searchEmployee(int id) throws Exception {
		Connection con=DBConnection.getConnection();
		PreparedStatement ps=con.prepareStatement("select*from employees where emp_id=? ");
		ps.setInt(1,id);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println(rs.getInt(1)+" "
					+rs.getString(2)+" "+rs.getDouble(3)+" "+rs.getString(4));
		}
		else {
			System.out.println("employee not found");
		}
		con.close();
		
	}
	
	 
}
