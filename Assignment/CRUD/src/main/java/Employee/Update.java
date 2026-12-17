package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Update {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/employee";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("update employee_det set emp_name='Bhuvan' where emp_id=1001");
		
		statement.executeUpdate();
		
		System.out.println("Data updated");
		
		connection.close();
}
}
