package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {
	
public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/employee";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("delete from employee_det where emp_id=1005");
		
		statement.execute();
		System.out.println("Data deleted");
		
		connection.close();

}

}
