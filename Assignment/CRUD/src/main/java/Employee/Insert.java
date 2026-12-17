package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {

		public static void main(String[] args) throws Exception {
			
		
			String url = "jdbc:postgresql://localhost:5432/employee";
			String usn = "postgres";
			String pwd = "root";
			
			Class.forName("org.postgresql.Driver");
			
			Connection connection = DriverManager.getConnection(url, usn, pwd);
			
			PreparedStatement statement = connection.prepareStatement("insert into employee_det values(1001, 'Johnny', 'IT', 9902089820)");
			PreparedStatement statement1 = connection.prepareStatement("insert into employee_det values(1002, 'Josna', 'Marketing', 9902089820)");
			PreparedStatement statement2 = connection.prepareStatement("insert into employee_det values(1003, 'Aarav', 'Manager', 9902089820)");
			PreparedStatement statement3 = connection.prepareStatement("insert into employee_det values(1004, 'Winnis', 'IT', 9902089820)");
			PreparedStatement statement4 = connection.prepareStatement("insert into employee_det values(1005, 'Lalith', 'Product', 9902089820)");
			
			statement.execute();
			statement1.execute();
			statement2.execute();
			statement3.execute();
			statement4.execute();
			
			System.out.println("records inserted");
			
			statement.close();
			statement1.close();
			statement2.close();
			statement3.close();
			statement4.close();
			
			connection.close();

		}

	}
