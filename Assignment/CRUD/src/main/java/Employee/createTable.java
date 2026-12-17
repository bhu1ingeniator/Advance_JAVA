package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class createTable {
	
	public static void main(String[] args) throws Exception {
		
		  String url = "jdbc:postgresql://localhost:5432/employee";
		  String username = "postgres";
		  String password = "root";
		  
		  Class.forName("org.postgresql.Driver");
		  
		  Connection connection = DriverManager.getConnection(url,username,password);
		  
		  PreparedStatement statement = connection.prepareStatement("create table employee_det(emp_id integer primary key, emp_name varchar(20),  dept_name varchar(20), phnum bigint)");
		  
		    statement.execute();
		    
			System.out.println("table created");
			
			
			connection.close();
		  
	}
}
