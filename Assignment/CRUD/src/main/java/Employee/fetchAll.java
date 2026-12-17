package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class fetchAll {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/employee";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("select * from employee_det");
		
		ResultSet executeQuery = statement.executeQuery();
		
		while(executeQuery.next()) {
			System.out.println(executeQuery.getInt(1));
			System.out.println(executeQuery.getString(2));
			System.out.println(executeQuery.getString(3));
			System.out.println(executeQuery.getLong(4));
			System.out.println("*************************");
		}

}
}
